package com.hmall.api.config;

import com.hmall.common.utils.UserContext;
import feign.Logger;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.context.annotation.Bean;

public class DefaultFeignConfig {
    @Bean
    public Logger.Level feignLogLevel(){
        return Logger.Level.FULL;
    }


    @Bean
    public RequestInterceptor userInfoInterceptor() {
        return new RequestInterceptor() {
            @Override
            public void apply(RequestTemplate template) {
                /*
                 * 服务A 依赖于 common 模块和 openFeign模块，common中定义的mvc拦截器作用于服务A,
                 * openFeign 模块也去依赖 common模块的 UserContext 中的static 的TreadLocal， 对于一个服务来说，
                 * 这个TreadLocal始终就是同一个， 可以拿到
                 * */
                Long userId = UserContext.getUser();
                if(userId != null) {
                    template.header("user-info", userId.toString());
                }
            }
        };

    }
}