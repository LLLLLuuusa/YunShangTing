package com.interfaceService;

import com.domain.pojo.User;

public interface UserService {
    /**
     * 登录
     * @param user
     * @return
     */
    User Login(User user);

    /**
     * 检查用户是否存在
     */
    boolean isUser(User user);

    /**
     * 发送验证码
     */
    void sendCode(User user);

    /**
     * 判断验证码是否正确
     */
    boolean JudgeCode(User user,String inputCode);

    /**
     * 注册
     */
    void register(User user);

    /**
     * 测试zookeeper连接
     */
    String testZookkeper();
}
