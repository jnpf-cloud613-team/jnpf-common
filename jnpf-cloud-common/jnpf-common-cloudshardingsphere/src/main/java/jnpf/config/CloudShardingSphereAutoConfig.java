package jnpf.config;

import com.alibaba.cloud.nacos.NacosConfigManager;
import com.alibaba.nacos.api.exception.NacosException;
import com.baomidou.dynamic.datasource.DynamicRoutingDataSource;
import jnpf.constant.GlobalConst;
import org.apache.shardingsphere.driver.api.yaml.YamlShardingSphereDataSourceFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
import java.io.IOException;
import java.sql.SQLException;

/**
 * @author JNPF开发平台组
 * @user N
 * @copyright 引迈信息技术有限公司
 * @date 2022/11/23 16:52
 */
@Configuration
@ConditionalOnClass(name = "org.springframework.cloud.loadbalancer.annotation.LoadBalancerClient")
@ConditionalOnProperty(prefix = "config", name = "sharding-sphere-enabled", havingValue = "true")
public class CloudShardingSphereAutoConfig {

    public static final String PREFIX = "shardingsphere";

    @Bean
    public Object initShardingSphereDataSource(@Qualifier("dataSourceSystem") DynamicRoutingDataSource dataSource, NacosConfigManager nacosConfigManager) throws SQLException, IOException, NacosException {
        String shardingContent = nacosConfigManager.getConfigService().getConfig("sharding-sphere.yaml", "DEFAULT_GROUP", 3000L);
        if(shardingContent != null) {
            DataSource source = YamlShardingSphereDataSourceFactory.createDataSource(shardingContent.getBytes(GlobalConst.DEFAULT_CHARSET));
            dataSource.addDataSource(PREFIX, source);
        }
        return null;
    }

}
