package com.domain.utils;

import java.util.UUID;

/**
 * 随机生成一个ID
 */
public class UuidUtils {
    public static String getID(){
        String uuid= UUID.randomUUID().toString();
        uuid = uuid.replace("-", "");
        return uuid;
    }
}
