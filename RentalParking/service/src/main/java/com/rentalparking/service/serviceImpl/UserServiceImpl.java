package com.rentalparking.service.serviceImpl;

import com.alibaba.dubbo.config.annotation.Service;
import com.domain.pojo.User;
import com.domain.utils.MailUtils;
import com.interfaceService.UserService;
import com.rentalparking.service.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.transaction.annotation.Transactional;

import java.util.concurrent.TimeUnit;

@Service(timeout=60000)//dubbo
@Transactional
public class UserServiceImpl implements UserService{
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private RedisTemplate redisTemplate;

    /**
     * 登录
     * @param user
     * @return
     */
    @Override
    public User Login(User user) { ;
        user=userMapper.SelectByNameAndPassword(user);
        return user;
    }

    /**
     * 检查用户是否存在
      */
    @Override
    public boolean isUser(User user){
        //检查用户是否已经存在
        if(userMapper.SelectByName(user)==null){
           return false;
        }
        //查询成功,说明用户已经存在
        return true;
    }

    /**
     * 发送验证码
     */
    @Override
    public void sendCode(User user) {
        //生成验证码
        String code="";
        for(int i=0;i<6;i++){
            code+=String.valueOf((int)(Math.random()*9+0));
        }
        System.out.println("code:"+code);
        //向Redis中插入验证码,10分钟后自动删除
        redisTemplate.opsForValue().set(user.getLicenseNumber(),code);
        redisTemplate.expire(user.getLicenseNumber(),10, TimeUnit.MINUTES);

        //发送邮箱
        System.out.println("准备发送至->"+user.getEmail());
        String context="<h1>确认你的邮件</h1><br>尊敬的"+user.getLicenseNumber()+
                "用户你好,您在本平台注册的验证码为"+code+"<br>"+
                "请在十分钟内完成注册操作,切不要将验证码透露其他人<br>" +
                "谢谢,车位出租平台";
        MailUtils.sendMail(user.getEmail(),context,code+" 是你的 车位出租平台 验证码");
        System.out.println("发送成功");
    }

    /**
     * 判断验证码是否正确
     * @param inputCode
     * @return
     */
    @Override
    public boolean JudgeCode(User user,String inputCode) {
        try{
            boolean flag=(redisTemplate.opsForValue().get(user.getLicenseNumber())).equals(inputCode);
            if(!flag){
                return false;
            }
            return true;
        }catch (Exception e){
            return false;
        }


    }


    /**
     * 注册
     * @param user
     */
    @Override
    public void register(User user) {
        //插入数据进入数据库
        userMapper.InsertByUser(user);
    }

    @Override
    public String testZookkeper() {
        System.out.println("连接成功");
        return "连接成功";
    }


}
