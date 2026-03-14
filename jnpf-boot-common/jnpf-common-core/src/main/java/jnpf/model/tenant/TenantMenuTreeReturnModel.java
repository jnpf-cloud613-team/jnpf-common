package jnpf.model.tenant;

import lombok.Data;

import java.util.List;

/**
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/3/12 15:26
 */
@Data
public class TenantMenuTreeReturnModel {
    private String fullName;
    private String icon;
    private Integer type;
    private Long sortCode;
    private String category;
    private boolean disabled;
    private String id;
    private String parentId;
    private Boolean hasChildren;
    private String urlAddress;
    private List<TenantMenuTreeReturnModel> children;
}
