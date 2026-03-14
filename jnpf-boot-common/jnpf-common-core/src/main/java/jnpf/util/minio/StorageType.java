package jnpf.util.minio;
import lombok.Data;

/**
 * 文件储存类型常量类
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司（https://www.jnpfsoft.com）
 * @date 2021-04-06
 */
@Data
public class StorageType {

    StorageType(){}
    /**
     * 本地存储
     */
    public static final String STORAGE = "local";

    /**
     * Minio存储
     */
    public static final String MINIO = "minio";

    /**
     * AliOSS存储
     */
    public static final String ALI_OSS = "aliyun-oss";

    /**
     * 七牛云
     */
    public static final String QINIU = "qiniu-kodo";

    /**
     * 腾讯云
     */
    public static final String TENCENT = "tencent-cos";

}
