package jnpf.database.datatype.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jnpf.constant.MsgCode;
import jnpf.database.datatype.db.interfaces.DtInterface;
import jnpf.database.datatype.limit.base.DtModelBase;
import jnpf.database.datatype.utils.DataTypeUtil;
import jnpf.database.datatype.viewshow.ViewDataTypeEnum;
import jnpf.exception.DataException;
import jnpf.util.StringUtil;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * 前端数据类型模型
 *
 * @author JNPF开发平台组 YanYu
 * @version V3.2.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/10/25
 */
@Data
@Accessors(chain = true)
@NoArgsConstructor
public class DtModelDTO extends DtModelBase {

    /**
     * 转换目标类型
     */
    @JsonIgnore
    private DtInterface convertTargetDtEnum;

    /**
     * 数据库取到的值(不用转换直接使用)
     */
    public static final String DB_VAL = "DB_VAL";
    /**
     * 使用固定值
     */
    public static final String FIX_VAL = "FIX_VAL";
    /**
     * 主要转换：前端传来的参数
     */
    public static final String VIEW_VAL = "VIEW_VAL";
    /**
     * 转换类型
     */
    private String convertType = VIEW_VAL;

    /**
     * 初始化创建表使用
     *
     * 析长度信息,例如 decimal(18,3) 中的 18,3
     * @param dataType 数据类型
     * @param dtLength 数据精度、标度信息
     * @param dbEncode 数据库类型
     */
    public DtModelDTO(String dataType, String dtLength, String dbEncode, boolean viewFlag) throws ClassNotFoundException {
        // 设置长度
        if (StringUtil.isEmpty(dtLength)) dtLength = "-1";
        if (dtLength.contains(",")) {
            String[] split = dtLength.split(",");
            if (Boolean.TRUE.equals(DataTypeUtil.numFlag(split[0], split[1]))) {
                charLength = Long.parseLong(split[0]);
                bitLength = Long.parseLong(split[0]);
                numPrecision = Integer.parseInt(split[0]);
                numScale = Integer.parseInt(split[1]);
            }
        } else {
            if (Boolean.TRUE.equals(DataTypeUtil.numFlag(dtLength))) {
                charLength = Long.parseLong(dtLength);
                bitLength = Long.parseLong(dtLength);
                numPrecision = Integer.parseInt(dtLength);
            }
        }
        // 1、根据前端信息判断内置数据标准类型枚举
        if(viewFlag) dtEnum = DtInterface.newInstanceByView(dataType, dbEncode);
        // 2、直接使用前端数据类型作为数据库类型查询
        if (dtEnum == null) dtEnum = DtInterface.newInstanceByDt(dataType, dbEncode);
        if (dtEnum == null) new DataException(MsgCode.DB013.get(dbEncode, dataType)).printStackTrace();
        convertTargetDtEnum = dtEnum;
    }

    /**
     * 初始化显示表使用
     *
     * @param charLength 字符串长度
     * @param numPrecision 精度
     * @param numScale 标度
     */
    public DtModelDTO(DtInterface dtEnum, Long charLength, Integer numPrecision, Integer numScale) {
        this.dtEnum = dtEnum;
        this.numPrecision = numPrecision;
        this.numScale = numScale;
        if (dtEnum.getCharLengthLm() != null) {
            this.charLength = charLength;
        } else if(dtEnum.getBitLengthLm() != null){
            this.bitLength = charLength;
        }
    }

    /**
     * 默认建表字符串数据类型（当数据类型失败时候，使用这个减低错误率）
     *
     * @param dbEncode 数据类型编码
     * @return 字符串数据类型Sql片段
     */
    public static String getStringFixedDt(String dbEncode) {
        DtInterface dtEnum = DtInterface.newInstanceByView(ViewDataTypeEnum.VARCHAR.getViewFieldType(), dbEncode);
        if (dtEnum != null) {
            DtModelDTO dto = new DtModelDTO(dtEnum, -1L, -1, -1);
            dto.setConvertType(FIX_VAL);
            return dto.convert().formatDataType();
        }
        return "varchar(50)";
    }

    public DtModel convert() {
        return dtEnum.getDtLimit().convert(this);
    }

}
