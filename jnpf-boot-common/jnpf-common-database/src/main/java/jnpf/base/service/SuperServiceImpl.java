package jnpf.base.service;

import com.github.yulichang.base.MPJBaseServiceImpl;
import jnpf.base.mapper.SuperMapper;

public abstract class SuperServiceImpl<M extends SuperMapper<T>, T> extends MPJBaseServiceImpl<M, T> implements SuperService<T> {



}
