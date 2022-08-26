package com.rentalparking.rental_controller.controller;

import com.domain.utils.QRCodeGenerator;
import com.google.zxing.WriterException;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

public class demo {

    public static void main(String[] args) {
        //生成二维码图片的路径
        String QR_CODE_IMAGE_PATH = "static/img/erweima.jpg";

        new QRCodeGenerator().generateQRCodeImage("这里是扫描二维码后看到的内容", 400, 400, QR_CODE_IMAGE_PATH);
    }

}
