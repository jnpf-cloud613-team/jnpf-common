package jnpf.database.datatype.sync.util;

import jnpf.base.ActionResult;
import jnpf.constant.MsgCode;
import jnpf.database.datatype.db.interfaces.DtInterface;
import jnpf.database.source.DbBase;
import jnpf.exception.DataException;

import java.lang.reflect.InvocationTargetException;
import java.util.*;

/**
 * 测试数据类型完整性
 *
 * @author JNPF开发平台组 YanYu
 * @version V3.3
 * @copyright 引迈信息技术有限公司
 * @date 2022-06-01
 */
public class DtSyncTest {

    DtSyncTest(){}
    public static ActionResult<Map<String, List<String>>> getConvertRules(String fromDbType, String toDbType)  {
        Map<String, List<String>> map = new LinkedHashMap<>();
        try {
            for (DtInterface dtInterface : DtInterface.getClz(fromDbType).getEnumConstants()) {
                List<String> list = new LinkedList<>();
                DtInterface[] allConverts = DtSyncUtil.getAllConverts(dtInterface, toDbType);
                for (DtInterface allConvert : allConverts) {
                    list.add(allConvert.getDataType());
                }
                map.put(dtInterface.getDataType(), list);
            }
        }catch (Exception e){
            e.getStackTrace();
        }
        return ActionResult.success(map);
    }

    public static ActionResult<Map<String, String>> getDefaultRules(String fromDbType, String toDbType) {
        Map<String, String> map = new LinkedHashMap<>();
        try {
            for (DtInterface dtInterface : DtInterface.getClz(fromDbType).getEnumConstants()) {
                DtInterface toFixCovert = DtSyncUtil.getToFixCovert(dtInterface, toDbType);
                if(toFixCovert != null){
                    map.put(dtInterface.getDataType(), toFixCovert.getDataType());
                }else {
                    throw  new DataException(MsgCode.DB006.get());
                }
            }
        }catch (Exception e){
            e.getStackTrace();
        }
        return ActionResult.success(map);
    }


    // 制表符
    public static String getTab(String str, String dbType){
        int num = str.length();
        String tab = "\t\t";
        if(DbBase.ORACLE.equals(dbType) || DbBase.DM.equals(dbType)){
            if(num >= 8){
                tab = "\t";
            }
        }else {
            if(num > 8){
                tab = "\t";
            }
        }
        return tab;
    }

}
