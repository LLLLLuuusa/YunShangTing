package com.rentalparking.rental_controller.controller;

import com.alibaba.dubbo.config.annotation.Reference;
import com.domain.constant.MessageConstant;
import com.domain.entity.Result;
import com.domain.pojo.User;
import com.interfaceService.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpSession;

@Controller
@RequestMapping("/login")
public class LoginController {
    @Reference(timeout=60000)//Dubbo
    private UserService userService;

    /**
     * 展示登录页面
     * @param modelAndView
     * @return
     */
    @RequestMapping("")
    public ModelAndView loginPage(ModelAndView modelAndView){
        modelAndView.setViewName("/pages/login.html");
        return modelAndView;
    }

    /**
     * 登录
     */
    @RequestMapping("/loginService")
    @ResponseBody
    public Result login(@RequestBody User user, HttpSession session){
        //访问用户服务登录功能
        System.out.println(user);
        user=userService.Login(user);
        //登录成功保存用户信息
        if(user==null){
            return new Result(false, MessageConstant.LOGIN_FAIL);
        }
        session.setAttribute("user",user);
        return new Result(true, MessageConstant.LOGIN_SUCCESS);
    }
}
