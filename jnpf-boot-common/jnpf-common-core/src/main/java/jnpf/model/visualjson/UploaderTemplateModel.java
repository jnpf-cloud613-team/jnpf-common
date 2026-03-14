package jnpf.model.visualjson;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/3/16 8:58
 */
@Data
public class UploaderTemplateModel {
    private String dataType;
    private List<String> selectKey = new ArrayList<>();
}
