package com.rentalparking.rental_controller.controller;

import com.alibaba.dubbo.config.annotation.Reference;
import com.domain.constant.MessageConstant;
import com.domain.entity.Result;
import com.domain.pojo.RentalItem;
import com.domain.pojo.Status;
import com.domain.pojo.User;
import com.domain.pojo.demo;
import com.interfaceService.RentalService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpSession;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/rental")
public class RentalController {
    @Reference//Dubbo
    private RentalService rentalService;

    /**
     * 租用页面
     * @param modelAndView
     * @return
     */
    @RequestMapping("")
    public ModelAndView rental(ModelAndView modelAndView){
        modelAndView.setViewName("/pages/rentalParking.html");
        return modelAndView;
    }

    /**
     * 判断用户输入的车位是否可用
     */
    @RequestMapping("/judgeRegion")
    @ResponseBody
    public Result judgeTime(@RequestBody RentalItem rentalItem){
        //调用service服务,确认数据是否存在(存在返回false,存在返回true)
        boolean flag=rentalService.selectAllRegion(rentalItem);
        if(flag){
            return new Result(false,MessageConstant.RENTAL_NOREGION);
        }
        return new Result(true,MessageConstant.RENTAL_SUCCESS);
    }

    /**
     * 添加出租信息
     * @param rentalItem
     * @param session
     * @return
     */
    @RequestMapping("/add_rental")
    @ResponseBody
    public Result add_renrtal(@RequestBody RentalItem rentalItem, HttpSession session){
        User user=(User)session.getAttribute("user");
        System.out.println(rentalItem);
        System.out.println(user);
        System.out.println(rentalItem.getTimeStart());
        System.out.println("准备执行service");
        rentalService.add(rentalItem,user);
        return new Result(true, MessageConstant.RENTAL_SUCCESS);
    }
}
