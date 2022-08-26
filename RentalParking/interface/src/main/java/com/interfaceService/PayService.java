package com.interfaceService;

import com.domain.pojo.User;

public interface PayService {
    /***
     * 等待用户支付
     * @param user
     */
    void waitingPay(User user);

    /***
     * 用户成功支付
     * @param licenseNumber
     */
    void successPay(String licenseNumber);

    Boolean isPay(User user);
}
