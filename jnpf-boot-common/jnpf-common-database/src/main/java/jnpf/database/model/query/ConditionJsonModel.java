package jnpf.database.model.query;
import lombok.Data;

/**
 * 高级查询
 *
 * @author JNPF开发平台组
 * @version V3.4.2
 * @copyright 引迈信息技术有限公司（https://www.jnpfsoft.com）
 * @date  2022/5/31
 */
@Data
public class ConditionJsonModel {
	private String field;
	private String fieldValue;
	private String symbol;
	private String tableName;
	private String jnpfKey;
	private String defaultValue;
	private String attr;
	/**
	 * 表单字段是否多选
	 */
	private boolean formMultiple;
}
