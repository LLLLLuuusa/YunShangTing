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
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/register")
public class RegisterController {
    @Reference(timeout=60000)//Dubbo
    private UserService userService;

    /**
     * 展示注册页面
     * @param modelAndView
     * @return
     */
    @RequestMapping("")
    public ModelAndView registerPage(ModelAndView modelAndView){
        modelAndView.setViewName("/pages/register.html");
        return modelAndView;
    }

    /**
     * 发送验证码
     */
    @RequestMapping("/sendCodeService")
    @ResponseBody
    public Result sendCode(@RequestBody User user){
        //验证用户是否已注册
        if(userService.isUser(user)){
            return new Result(false, MessageConstant.ISUSER_FAIL);
        }
        //发送验证码
        userService.sendCode(user);

        //发送消息
        return new Result(true, MessageConstant.SENDCODE_SUCCESS);
    }

    /**
     * 注册
     */
    @RequestMapping("/registerService")
    @ResponseBody
    public Result register(@RequestBody RegisterUser registerUser){
        System.out.println(registerUser);
        User user=registerUser.getUser();
        //验证用户是否已注册
        if(userService.isUser(user)){
            return new Result(false, MessageConstant.ISUSER_FAIL);
        }
        //验证验证码是否正确
        if(!userService.JudgeCode(user,registerUser.getCode())){
            return new Result(false, MessageConstant.JUDGECODE_FAIL);
        }
        //进行注册
        userService.register(user);

        //发送消息
        return new Result(true, MessageConstant.REGISTER_SUCCESS);
    }
}
