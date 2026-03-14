package jnpf.model.tenant;

import com.fasterxml.jackson.annotation.JsonInclude;
import jnpf.util.treeutil.SumTree;
import lombok.Data;


/**
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/3/12 15:26
 */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TenantMenuTreeModel extends SumTree<TenantMenuTreeModel> {
    private String fullName;
    private String icon;
    private Integer type;
    private Long sortCode;
    private String category;
    private boolean disabled;
    private String urlAddress;
}
