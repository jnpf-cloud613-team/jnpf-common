package jnpf.filter;

import jnpf.handler.IRestHandler;
import jnpf.wrapper.MyRequestWrapper;
import jnpf.wrapper.MyResponseWrapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 请求内容
 */
@Slf4j
@Order(-97)
public class RequestWrapperFilter extends OncePerRequestFilter {

    private List<IRestHandler> handlers;

    public RequestWrapperFilter(List<IRestHandler> handlers) {
        this.handlers = handlers;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        if(handlers.isEmpty()){
            filterChain.doFilter(request, response);
        } else {
            MyRequestWrapper myRequest = new MyRequestWrapper(request, handlers);
            MyResponseWrapper wrapResponse = new MyResponseWrapper(response, handlers);
            filterChain.doFilter(myRequest, wrapResponse);
            wrapResponse.doFinal();
        }
    }

}
