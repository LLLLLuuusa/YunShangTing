package com.interfaceService;

import com.domain.pojo.HireItem;
import com.domain.pojo.Status;
import com.domain.pojo.User;

import java.util.List;

public interface HireService {
    /**
     * 添加出租信息
     */
    void add(HireItem hireItem, User user,Status status);

    /**
     * 验证商单是否存在
     */
    Status isRental(HireItem hireItem);


    /**
     * 显示小区信息
     * @param hireItem
     * @return
     */
    List<String> showVillage(HireItem hireItem);

    /**
     * 显示车位信息
     * @param hireItem
     * @return
     */
    List<String> showRegion(HireItem hireItem);

    /**
     * 显示状态
     * @param hireItem
     * @return
     */
    Status showStatus(HireItem hireItem);
}
