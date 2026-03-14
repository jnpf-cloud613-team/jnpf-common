package jnpf.model;

import lombok.Data;

import java.util.List;

/**
 *
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 */
@Data
public class FlowWorkModel {
    private String id;
    private String fullName;
    private String icon;
    private String enCode;
    private List<FlowWorkModel> children;
}
