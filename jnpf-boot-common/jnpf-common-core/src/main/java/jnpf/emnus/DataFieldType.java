package jnpf.emnus;
/**
 * 数据权限字段类型
 *
 * @author JNPF开发平台组
 * @version V3.2
 * @copyright 引迈信息技术有限公司（https://www.jnpfsoft.com）
 * @date  2021/10/8
 */
public enum DataFieldType {
	/**
	 * 浮点型
	 */
	DOUBLE("Double"),
	/**
	 * 字符型
	 */
	VARCHAR("String"),

	/**
	 * 数值型
	 */
	NUMBER("Int32");

	private String message;

	public String getMessage() {
		return message;
	}

	DataFieldType(String message) {
		this.message = message;
	}
}
