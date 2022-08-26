package com.rentalparking.rental_controller.controller;

import com.alibaba.dubbo.config.annotation.Reference;
import com.domain.constant.MessageConstant;
import com.domain.entity.Result;
import com.domain.pojo.RegisterUser;
import com.domain.pojo.User;
import com.interfaceService.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpSession;

@Controller
@RequestMapping("/user")
public class UserController {
    @Reference(timeout=60000)//Dubbo
    private UserService userService;


    /**
     * 用户页面页面
     * @param modelAndView
     * @return
     */
    @RequestMapping("")
    public ModelAndView homePage(ModelAndView modelAndView){
        modelAndView.setViewName("/pages/User.html");
        return modelAndView;
    }

    /**
     * 测试连接
     */
    @RequestMapping("/test")
    @ResponseBody
    public String test(){
        return userService.testZookkeper();
    }



}
