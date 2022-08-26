package com.rentalparking.rental_controller.controller;

import com.alibaba.dubbo.config.annotation.Reference;
import com.domain.constant.MessageConstant;
import com.domain.entity.Result;
import com.domain.pojo.User;
import com.interfaceService.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpSession;

@Controller
public class MainController {
    @Reference//Dubbo
    private UserService userService;

    /**
     * 展示主页面,由于目前主页面就是租用,所有用/hire
     * @param modelAndView
     * @return
     */
    @RequestMapping("/main")
    public ModelAndView loginMainPage(ModelAndView modelAndView){
        modelAndView.setViewName("/pages/main.html");
        return modelAndView;
    }

    /**
     * 首页
     * @param modelAndView
     * @return
     */
    @RequestMapping("/")
    public ModelAndView indexPage(ModelAndView modelAndView){
        modelAndView.setViewName("/pages/index.html");
        return modelAndView;
    }

    /**
     * 获取User数据
     */
    @RequestMapping("/main/getUserService")
    @ResponseBody
    public Result getUser(HttpSession session){
        User user=(User)session.getAttribute("user");
        //发送消息
        if(user!=null){
            return new Result(true, MessageConstant.LOGIN_SUCCESS,user.getLicenseNumber());
        }else {
            return new Result(false, MessageConstant.LOGIN_FAIL_);
        }

    }
}
