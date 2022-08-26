package com.rentalparking.rental_controller.controller;

import com.alibaba.dubbo.config.annotation.Reference;
import com.domain.pojo.Device;
import com.interfaceService.DeviceService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import java.util.Date;

@Controller
@RequestMapping("/device")
public class DeviceController {
    @Reference//Dubbo
    private DeviceService deviceService;

    /**
     * 设备检测到车牌,确认是否打开车锁
     * @param
     * @return
     */
    @RequestMapping("/open")
    @ResponseBody
    public long openDevice(@RequestParam("ID") String idName, @RequestParam("licenseNumber") String licenseNumber){
        //根据设备ID和车牌
        Device device=deviceService.open(idName, licenseNumber);
        //没有租用,返回租用时间 0分钟
        if (device==null){
            System.out.println("没有租用");
            return 0;
        }
        //查询到有租用信息,检测是否在租用时间内使用设备(避免没有及时删信息时还继续使用)
        Date now=new Date();//当前日期
        if(now.getTime()<=device.getHtimeStart().getTime()||now.getTime()>=device.getHtimeEnd().getTime()){
            System.out.println("不在租用时间");
            return 0;
        }

        //所有信息检查完毕,车牌和设备匹配,返回可用的时间
        int time=Math.toIntExact((device.getHtimeEnd().getTime() - now.getTime() ) / (1000*60));
        System.out.println(licenseNumber+"已成功租用返回时间"+time);
        return time;
    }

    /**
     * 车俩移开,判断是否超时
     * @param
     * @return
     */
    @RequestMapping("/overTime")
    @ResponseBody
    public void overTimeDevice(@RequestParam("ID") String idName, @RequestParam("licenseNumber") String licenseNumber,@RequestParam("overtime") int overtime){
        System.out.println(idName+licenseNumber+"已超时"+overtime+"分钟");
    }


}
