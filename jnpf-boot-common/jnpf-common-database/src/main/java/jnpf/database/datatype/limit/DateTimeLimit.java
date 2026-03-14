package jnpf.database.datatype.limit;

import jnpf.database.datatype.db.interfaces.DtLimitBase;
import jnpf.database.datatype.model.DtModel;
import jnpf.database.datatype.model.DtModelDTO;
import lombok.NoArgsConstructor;

/**
 * 时间数据类型
 *
 * @author JNPF开发平台组 YanYu
 * @version V3.3
 * @copyright 引迈信息技术有限公司
 * @date 2022-06-06
 */
@NoArgsConstructor
public class DateTimeLimit extends DtLimitBase {

    public static final String CATEGORY = "type-DateTime";
    public static final String JAVA_TYPE = "date";

    public DateTimeLimit(Boolean modify){
        super();
        this.isModifyFlag = modify;
    }

    @Override
    public String initDtCategory() {
        return CATEGORY;
    }

    @Override
    public DtModel convert(DtModelDTO dtModelDTO){
        DtModel dataTypeModel = new DtModel(dtModelDTO.getConvertTargetDtEnum());
        if(Boolean.TRUE.equals(this.getIsModifyFlag())){
            dataTypeModel.setFormatLengthStr("");
        }
        return dataTypeModel;
    }

}
