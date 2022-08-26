package com.rentalparking.rental_controller.controller;

import com.domain.constant.MessageConstant;
import com.domain.entity.Result;
import com.domain.pojo.HireItem;
import com.domain.pojo.Status;
import com.domain.pojo.User;
import com.domain.utils.QRCodeGenerator;
import org.springframework.stereotype.Controller;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;


@Controller
public class demoController {

    @RequestMapping("/demo")
    @ResponseBody
    public String demo(HttpServletRequest request){
        /** 获取静态文件的路径 .*/
//        File file = new File("src/main/resources/static/img/erweima.jpg");
//        String QR_CODE_IMAGE_PATH = file.getPath();
        System.out.println(request.getRequestURL());
        String dir=System.getProperty("user.dir");
        System.out.println(dir);
//        String QR_CODE_IMAGE_PATH=dir+"\\rental_controller\\src\\main\\resources\\static\\img\\erweima.jpg";
        String QR_CODE_IMAGE_PATH="rental_controller"+File.separator+"src"+File.separator+"main"+File.separator+"resources"+File.separator+"static"+File.separator+"img"+File.separator+"erweima.jpg";

        new QRCodeGenerator().generateQRCodeImage("这里是扫描二维码后看到的内容", 400, 400, QR_CODE_IMAGE_PATH);
        return "保存成功";
    }

    //@RequestMapping(value = "/demo2",method = RequestMethod.GET)

//    @GetMapping(value="/demo2",produces = "text/html;charset=ASCII")
    @RequestMapping("/demo2")
    @ResponseBody
    public int demo2(@RequestParam("ID") String ID,@RequestParam("licenseNumber") String chepai){
        System.out.println(ID+":"+chepai);
        return 0;
    }

    @RequestMapping("/demo3")
    @ResponseBody
    public int demo3(@RequestParam("ID") String idName, @RequestParam("chepai") String licenseNumber){
        System.out.println(idName+licenseNumber);
        return 0;
    }

}
