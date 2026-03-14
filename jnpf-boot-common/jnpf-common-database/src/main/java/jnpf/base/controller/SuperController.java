package jnpf.base.controller;

import jnpf.base.service.SuperService;
import org.springframework.beans.factory.annotation.Autowired;

import java.lang.reflect.ParameterizedType;

public abstract class SuperController<S extends SuperService<T>, T> {


    protected S baseService;

    @Autowired
    public void setBaseService(S baseService) {
        this.baseService = baseService;
    }

    Class<T> entityClass = null;

    public Class<T> getEntityClass() {
        if (entityClass == null) {
            this.entityClass = (Class<T>) ((ParameterizedType) this.getClass().getGenericSuperclass()).getActualTypeArguments()[1];
        }
        return this.entityClass;
    }

    public S getBaseService() {
        return baseService;
    }

}
