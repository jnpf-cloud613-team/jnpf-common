package jnpf.model.tenant;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/3/12 15:27
 */
@Data
public class TenantMenuVO {
    @Schema(description = "权限模型集合")
    List<TenantMenuTreeReturnModel> list = new ArrayList<>();
    @Schema(description = "id集合")
    List<String> ids = new ArrayList<>();
    //all字段里面不包括菜单id
    @Schema(description = "所有的id")
    List<String> all = new ArrayList<>();
}
