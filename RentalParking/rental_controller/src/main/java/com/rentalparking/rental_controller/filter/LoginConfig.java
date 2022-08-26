package com.rentalparking.rental_controller.filter;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import javax.servlet.http.HttpSession;

///**
// * 〈一句话功能简述〉<br>
// * 〈自定义配置类〉
// *
// * @author 丶Zh1Guo
// * @create 2018/11/22
// * @since 1.0.0
// */
//@Configuration
//public class LoginConfig implements WebMvcConfigurer {
//    /**
//     * 该方法用于注册拦截器
//     * 可注册多个拦截器，多个拦截器组成一个拦截器链
//     */
//    @Override
//    public void addInterceptors(InterceptorRegistry registry) {
//
//        // addPathPatterns 添加路径
//        // excludePathPatterns 排除路径
//        InterceptorRegistration registration = registry.addInterceptor(new LoginInterceptor());
//        registration.addPathPatterns("/**"); // 拦截sys路径下的url
//        registration.excludePathPatterns(
//                "/",            //首页
//                "/login",
//                "/login/*",            //登录
//                "/register",
//                "/register/*",          //注册
//                "/error",
//                "/demo",
//                "/favicon.ico",
//                "/js/*",
//                "/**/*.html",            //html静态资源
//                "/**/*.js",              //js静态资源
//                "/**/*.css",             //css静态资源
//                "/**/*.woff",
//                "/**/*.ttf",
//                "/**/*.png",
//                "/**/*.jpg",
//                "/**/*.txt"
//
//
//        );
//    }
//}