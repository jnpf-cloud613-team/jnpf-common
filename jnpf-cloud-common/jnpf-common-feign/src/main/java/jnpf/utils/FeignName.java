package jnpf.utils;

import jnpf.constant.ModuleName;
import lombok.Data;

/**
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/3/16 10:51
 */
@Data
public class FeignName {

    FeignName(){}

    public static final String SYSTEM_SERVER_NAME = ModuleName.SYSTEM_SERVER_NAME;

    public static final String MESSAGE_SERVER_NAME = ModuleName.MESSAGE_SERVER_NAME;

    public static final String VUSUALDEV_SERVER_NAME = ModuleName.VUSUALDEV_SERVER_NAME;

    public static final String EXAMPLE_SERVER_NAME = ModuleName.EXAMPLE_SERVER_NAME;

    public static final String EXTEND_SERVER_NAME = ModuleName.EXTEND_SERVER_NAME;

    public static final String APP_SERVER_NAME = ModuleName.APP_SERVER_NAME;

    public static final String WORKFLOW_SERVER_NAME = ModuleName.WORKFLOW_SERVER_NAME;

    public static final String FILE_SERVER_NAME = ModuleName.FILE_SERVER_NAME;

    public static final String PERMISSION_SERVER_NAME = ModuleName.PERMISSION_SERVER_NAME;

    public static final String FORM_SERVER_NAME = ModuleName.FORM_SERVER_NAME;

    public static final String OAUTH_SERVER_NAME = ModuleName.OAUTH_SERVER_NAME;

    public static final String SCHEDULE_SERVER_NAME = ModuleName.SCHEDULE_SERVER_NAME;

    public static final String VISUALDATA_SERVER_NAME = ModuleName.VISUALDATA_SERVER_NAME;

}
