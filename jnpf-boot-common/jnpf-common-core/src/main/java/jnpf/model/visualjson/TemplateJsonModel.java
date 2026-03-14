package jnpf.model.visualjson;
import jnpf.emnus.TemplateEnum;
import lombok.Data;

/**
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/3/16 8:56
 */
@Data
public class TemplateJsonModel {
    private String fieldName;
    private String field;
    private String defaultValue;
    private String jnpfKey;
    private String dataType;
    private String id;
    private String required;
    private Boolean isSubTable = false;
    private String relationField;
    private String msgTemplateId;
    private Integer sourceType = TemplateEnum.FIELD.getCode();
}
