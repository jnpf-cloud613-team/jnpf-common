package jnpf.database.plugins;

import cn.dev33.satoken.context.SaHolder;
import jnpf.util.StringUtil;
import jnpf.util.UserProvider;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.util.function.Consumer;

public interface ITenantPlugin {

    default void printNoTenant(Consumer<NoTenantInfoModel> logConsumer){
        String stack = null;
        String userId = UserProvider.getUser().getTenantId();
        String token = UserProvider.getToken();
        String url = SaHolder.getRequest().getRequestPath();
        if(url == null){
            try{
                stack = StringUtils.join(Thread.currentThread().getStackTrace(), "\n");
            }catch (Exception e){
                e.getStackTrace();
            }
        }
        logConsumer.accept(new NoTenantInfoModel(token, url, stack, userId));
    }

}

@Data
@AllArgsConstructor
class NoTenantInfoModel{
    private String token;
    private String url;
    private String stack;
    private String userId;
}