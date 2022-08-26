package com.rentalparking.rental_controller.filter;

import com.domain.pojo.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * 〈一句话功能简述〉<br>
 * 〈拦截器〉
 *
 * @author 丶Zh1Guo
 * @create 2018/11/22
 * @since 1.0.0
 */
//public class LoginInterceptor implements HandlerInterceptor {
//    private Logger logger = LoggerFactory.getLogger(LoginInterceptor.class);
//
//    // 在请求处理之前，只有返回true才会执行请求
//    @Override
//    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
//        logger.info("[拦截器]启动登录状态拦截");
//        // 得到session
//        HttpSession session = request.getSession();
//        logger.info("[拦截器]sessionID:" + session.getId());
//        // 得到用户信息
//        User userInfo = (User)session.getAttribute("user");
//        //判断用户是否登录
//        if (userInfo != null) {
//            logger.info("[拦截器]用户已经登录,用户名，密码：" + session.getAttribute("user"));
//            return true;
//        } else {
//            //不存在跳转至登录页
//            logger.info("[拦截器]:" + request.getRequestURI() + "被拦截");
////            request.getRequestDispatcher("/login").forward(request,response);
////            response.sendRedirect( "/login");    // 跳转到首页登录
//            response.sendRedirect("http://www.LLLLLuuusa.top/login");    // 跳转到首页登录
//            logger.info("[拦截器]用户没有登录,已跳转到www.LLLLLuuusa.top/login");
//            return false;
//        }
//    }
//
//    // 视图渲染后执行
//    @Override
//    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
//
//    }
//
//    // 请求处理后，视图渲染前
//    @Override
//    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
//
//    }
//}