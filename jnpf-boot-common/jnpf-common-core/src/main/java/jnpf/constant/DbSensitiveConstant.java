package jnpf.constant;
import lombok.Data;

/**
 * 数据库敏感词
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司（https://www.jnpfsoft.com）
 * @date 2022-01-12
 */
@Data
public class DbSensitiveConstant {

    DbSensitiveConstant(){}

    /**
     * 数据库敏感词
     * INSERT,DELETE,UPDATE 不为敏感字
     */
    public static final String SENSITIVE = "CREATE,UNIQUE,CHECK,DEFAULT,DROP,INDEX,ALTER,TABLE,VIEW";

    /**
     * 数据库敏感词
     * INSERT,DELETE,UPDATE 不为敏感字
     */
    public static final String PRINT_SENSITIVE = SENSITIVE + ",INSERT,DELETE,UPDATE";

    /**
     * 文件路径敏感词
     */
    public static final String FILE_SENSITIVE = "<,>,/,\\\\,:,|";
}
