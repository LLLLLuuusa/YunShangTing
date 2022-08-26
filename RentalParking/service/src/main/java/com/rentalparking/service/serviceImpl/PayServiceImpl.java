package com.rentalparking.service.serviceImpl;

import com.alibaba.dubbo.config.annotation.Service;
import com.domain.pojo.User;
import com.interfaceService.PayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;

import java.util.concurrent.TimeUnit;

@Service(timeout=60000)//dubbo
public class PayServiceImpl implements PayService {
    @Autowired
    private RedisTemplate redisTemplate;

    @Override
    public void waitingPay(User user) {
        //向Redis中插入验证码,10分钟后自动删除
        redisTemplate.opsForValue().set(user.getLicenseNumber()+"paycode",0);
        redisTemplate.expire(user.getLicenseNumber()+"paycode",10, TimeUnit.MINUTES);

    }

    @Override
    public void successPay(String licenseNumber) {
        redisTemplate.opsForValue().set(licenseNumber+"paycode",1);
        redisTemplate.expire(licenseNumber+"paycode",10, TimeUnit.MINUTES);
    }

    @Override
    public Boolean isPay(User user) {
        int code=(Integer)redisTemplate.opsForValue().get(user.getLicenseNumber()+"paycode");
        if(code == 1){
            return true;
        }
        return false;
    }
}
