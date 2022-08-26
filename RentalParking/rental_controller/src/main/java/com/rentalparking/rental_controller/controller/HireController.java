package com.rentalparking.rental_controller.controller;

import com.alibaba.dubbo.config.annotation.Reference;
import com.domain.constant.MessageConstant;
import com.domain.entity.Result;
import com.domain.pojo.*;
import com.domain.utils.QRCodeGenerator;
import com.interfaceService.HireService;
import com.interfaceService.PayService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

@Controller
@RequestMapping("/hire")
public class HireController {
    @Reference//Dubbo
    private HireService hireService;

    @Reference//Dubbo
    private PayService payService;

    /**
     * 添加租用信息
     * @param
     * @param session
     * @return
     */
    @RequestMapping("/add_hire")
    @ResponseBody
    public Result add_hire(@RequestBody HireItem hireItem, HttpSession session){
        //获取数据
        User user=(User)session.getAttribute("user");

        //验证用户输入的信息数据库是否存在
        Status status=hireService.isRental(hireItem);
        if(status==null){
            return new Result(false,MessageConstant.HIRE_NORENTAL);
        }

        //验证用户输入的时间是否正确
        //(用户在输入表单时,已经进行过一次时间判断,而在添加时又使用一次表单判断是为了防止
        //有人恶意跳过表单验证,直接添加,所以在添加的时候得在判断一次)
        if(hireItem.getTimeStart().getTime()<status.getRtimeStart().getTime()
                ||hireItem.getTimeEnd().getTime()>status.getRtimeEnd().getTime()){
            return new Result(false,MessageConstant.JUDGE_TIME_FAIL);
        }

        //添加数据
        hireService.add(hireItem,user,status);

        //响应数据
        return new Result(true, MessageConstant.HIRE_SUCCESS);
    }


    /**
     * 租用页面
     * @param modelAndView
     * @return
     */
    @RequestMapping("")
    public ModelAndView loginPage(ModelAndView modelAndView){
        modelAndView.setViewName("/pages/hireParking.html");
        return modelAndView;
    }

    /**
     * 显示小区信息
     * @param hireItem
     * @return
     */
    @RequestMapping("/showVillage")
    @ResponseBody
    public Result showVillage(@RequestBody HireItem hireItem){
        List<String> village=hireService.showVillage(hireItem);
        if(village!=null&&!village.isEmpty()){
            return new Result(true, MessageConstant.QUERY_RENTAL_SUCCESS,village);
        }else{
            return new Result(false,MessageConstant.QUERY_RENTAL_FAIL);
        }

    }


    /**
     * 显示车位信息
     * @param hireItem
     * @return
     */
    @RequestMapping("/showRegion")
    @ResponseBody
    public Result showRegion(@RequestBody HireItem hireItem) {
        List<String> regions=hireService.showRegion(hireItem);
        if(regions!=null&&!regions.isEmpty()){
            return new Result(true,MessageConstant.QUERY_RENTAL_SUCCESS,regions);
        }else{
            return new Result(false,MessageConstant.QUERY_RENTAL_FAIL);
        }
    }

    /**
     * 显示车位信息
     * @param hireItem
     * @return
     */
    @RequestMapping("/showStatus")
    @ResponseBody
    public Result showStatus(@RequestBody HireItem hireItem) {
        HashMap<String,Object> parm=new HashMap<>();
        //查询数据库
        Status status =hireService.showStatus(hireItem);
        parm.put("timeStart",status.getRtimeStart());
        parm.put("timeEnd",status.getRtimeEnd());
        parm.put("price", status.getPrice());

        //根据时间判断当前状态:待机,可用(待机指还未到达开启时间,可提前租用)
        Date now=new Date();//当前日期
        if(now.getTime()<=status.getRtimeStart().getTime()){
            parm.put("statusString","待机");
        }else {
            parm.put("statusString","可用");
        }

        //时间格式化t
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        parm.put("timeStartString",sdf.format(status.getRtimeStart()));
        parm.put("timeEndString",sdf.format(status.getRtimeEnd()));


        //响应请求
        return new Result(true,MessageConstant.QUERY_RENTAL_SUCCESS,parm);
    }


    /**
     * 判断用户输入的时间点能否用
     * @param parm
     * @return
     */
    @RequestMapping("/judgeTime")
    @ResponseBody
    public Result judgeTime(@RequestBody Map parm){
        //获取数据
        //提前数据时,若没有车位时间数据,直接返回时间错误
        if(parm.get("timeStartStatus").equals("")||parm.get("timeEndStatus").equals("")||parm.get("timeInput")==null){
            return new Result(false,MessageConstant.JUDGE_TIME_FAIL);
        }
        List<String> timeInput = (List)parm.get("timeInput");
        Date timeStartInput=null;
        Date timeEndInput=null;
        Date timeStartStatus=null;
        Date timeEndStatus=null;
        DateFormat bfinput = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
        DateFormat bf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            timeStartInput = bfinput.parse(timeInput.get(0));
            timeEndInput = bfinput.parse(timeInput.get(1));
            timeStartStatus = bf.parse((String)parm.get("timeStartStatus"));
            timeEndStatus = bf.parse((String)parm.get("timeEndStatus"));
        } catch (ParseException e) {
            e.printStackTrace();
        }



        //判断时间
        Result result;
        timeStartInput.setTime(timeStartInput.getTime()+28800000);
        timeEndInput.setTime(timeEndInput.getTime()+28800000);

        if(timeStartInput.getTime()>=timeStartStatus.getTime()&&timeEndInput.getTime()<=timeEndStatus.getTime()){
            result=new Result(true,MessageConstant.JUDGE_TIME_SUCCESS);
        }else{
            result=new Result(false,MessageConstant.JUDGE_TIME_FAIL);
        }


        //响应数据
        return result;
    }


    @RequestMapping("/pay")
    @ResponseBody
    public void pay(@RequestParam("money") String money,@RequestParam("licenseNumber") String licenseNumber,HttpSession session){
        payService.successPay(licenseNumber);

        System.out.println("收到:"+money);

    }

    @RequestMapping("/ispay")
    @ResponseBody
    public int ispay(HttpSession session){
        //获取数据
        User user=(User)session.getAttribute("user");

        Boolean flag=payService.isPay(user);
        if(flag==null||!flag){
            System.out.println("未支付");
            return 0;
        }
        System.out.println("已支付");
        return 1;

    }

    @RequestMapping("/getErweima")
    @ResponseBody
    public void getErweima(HttpServletRequest request, HttpServletResponse response,HttpSession session){
        User user=(User)session.getAttribute("user");

        String url= String.valueOf(request.getRequestURL()).replace("getErweima", "pay?money=1&licenseNumber="+user.getLicenseNumber());
        String QR_CODE_IMAGE_PATH="rental_controller"+ File.separator+"src"+File.separator+"main"+File.separator+"resources"+File.separator+"static"+File.separator+"img"+File.separator+"erweima.png";

        BufferedImage image = new QRCodeGenerator().generateQRCodeImage(url, 400, 400, QR_CODE_IMAGE_PATH);

        try {
            ImageIO.write(image,"PNG",response.getOutputStream());
        } catch (IOException e) {
            e.printStackTrace();
        }

        //redis等待用户10分钟内付款
        payService.waitingPay(user);
    }

}
