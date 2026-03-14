package jnpf.database.plugins;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.injector.AbstractMethod;
import com.baomidou.mybatisplus.core.injector.AbstractSqlInjector;
import com.baomidou.mybatisplus.core.injector.DefaultSqlInjector;
import com.baomidou.mybatisplus.core.injector.ISqlInjector;
import com.baomidou.mybatisplus.core.metadata.TableInfo;
import com.baomidou.mybatisplus.core.plugins.IgnoreStrategy;
import com.baomidou.mybatisplus.core.plugins.InterceptorIgnoreHelper;
import jnpf.config.ApplicationStartErrorCheck;
import jnpf.constant.KeyConst;
import jnpf.util.ReflectionUtil;
import org.apache.ibatis.builder.MapperBuilderAssistant;
import org.apache.ibatis.session.Configuration;
import org.springframework.cglib.proxy.MethodProxy;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.*;


/**
 * MyBatisPlus自定义方法实现
 * 给默认方法新增IgnoreLogic结尾的方法用于操作已逻辑删除的数据
 *
 * @author JNPF开发平台组
 * @user N
 * @copyright 引迈信息技术有限公司
 * @date 2023/02/06 10:29
 */
public class MyDefaultSqlInjector extends DefaultSqlInjector {

    private AbstractSqlInjector sqlInjector;
    public static final String IGNORE_LOGIC_PREFIX = "Ilg";

    //MP、MPJ的MP方法名集合
    protected static final Set<String> IGNOREMETHOD = new HashSet<>();


    public MyDefaultSqlInjector(ISqlInjector sqlInjector) {
        if (Objects.nonNull(sqlInjector) && sqlInjector instanceof AbstractSqlInjector) {
            this.sqlInjector = (AbstractSqlInjector) sqlInjector;
        }
    }

    @Override
    public List<AbstractMethod> getMethodList(Configuration configuration, Class<?> mapperClass, TableInfo tableInfo) {
        return sqlInjector == null ? super.getMethodList(configuration, mapperClass, tableInfo) : sqlInjector.getMethodList(configuration, mapperClass, tableInfo);
    }

    @Override
    public void inspectInject(MapperBuilderAssistant builderAssistant, Class<?> mapperClass) {
        // 多线程初始化Mybatis接口
        ApplicationStartErrorCheck.getApplicationInitThreadPool().execute(() -> {
            try {
                super.inspectInject(builderAssistant, mapperClass);
            } catch (Exception e) {
                ApplicationStartErrorCheck.setStartError();
                throw e;
            }
        });
    }

    public void handleAddMappedStatement(Object o, Method method, Object[] objects) throws IllegalAccessException {
        //记录自带的方法
        if (method.getName().equals("addMappedStatement") && objects.length > 1 && objects[1] instanceof String) {
            String id = (String) objects[1];
            Field builderAssistantField = ReflectionUtils.findField(AbstractMethod.class, "builderAssistant");
            if (builderAssistantField != null) {
                ReflectionUtils.makeAccessible(builderAssistantField);
                Object field = ReflectionUtils.getField(builderAssistantField, o);
                if (field instanceof MapperBuilderAssistant) {
                    MapperBuilderAssistant builderAssistant = (MapperBuilderAssistant) field;
                    String namespace = builderAssistant.getCurrentNamespace();
                    String msId = builderAssistant.applyCurrentNamespace(id, false);
                    Field ignoreCacheField = ReflectionUtils.findField(InterceptorIgnoreHelper.class, "IGNORE_STRATEGY_CACHE");
                    if (ignoreCacheField != null) {
                        ReflectionUtils.makeAccessible(ignoreCacheField);
                        Map<String, IgnoreStrategy> cache = (Map<String, IgnoreStrategy>) ignoreCacheField.get(null);
                        //将自带方法加入排除列表
                        IgnoreStrategy ignoreStrategy;
                        if (cache.containsKey(msId)) {
                            ignoreStrategy = cache.get(msId);
                        } else {
                            ignoreStrategy = IgnoreStrategy.builder().build();
                            if (cache.containsKey(namespace)) {
                                BeanUtil.copyProperties(cache.get(namespace), ignoreStrategy);
                            }
                            cache.put(msId, ignoreStrategy);
                        }
                        Map<String, Boolean> others = ignoreStrategy.getOthers();
                        if (others == null) {
                            others = new HashMap<>();
                            ignoreStrategy.setOthers(others);
                        }
                        others.putIfAbsent(IGNORE_LOGIC_PREFIX, true);
                    }
                }
            }
        }
    }

    public void handleInject(Object o, Method method, Object[] objects, MethodProxy methodProxy) throws Throwable {
        String packageName = o.getClass().getPackage().getName();
        //生成忽略逻辑删除的MP、MPJ的MP自带方法
        if (method.getName().equals("inject") &&
                (packageName.startsWith("com.baomidou.mybatisplus.core.injector.methods") || packageName.startsWith("com.github.yulichang.method.mp"))) {
            TableInfo tableInfo = (TableInfo) objects[3];
            if (tableInfo.isWithLogicDelete()) {
                String methodName = (String) ReflectionUtil.getFieldValue(o, KeyConst.METHOD_NAME);
                try {
                    ReflectionUtil.setFieldValue(tableInfo, "withLogicDelete", false);
                    ReflectionUtil.setFieldValue(o, KeyConst.METHOD_NAME, methodName + IGNORE_LOGIC_PREFIX);
                    methodProxy.invokeSuper(o, objects);
                    IGNOREMETHOD.add(methodName);
                } finally {
                    ReflectionUtil.setFieldValue(o, KeyConst.METHOD_NAME, methodName);
                    ReflectionUtil.setFieldValue(tableInfo, "withLogicDelete", true);
                }

            }
        }
    }

}
