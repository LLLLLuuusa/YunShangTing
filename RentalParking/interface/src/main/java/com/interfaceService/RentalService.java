package com.interfaceService;

import com.domain.pojo.RentalItem;
import com.domain.pojo.Status;
import com.domain.pojo.User;

import java.util.List;
import java.util.Map;

public interface RentalService {
    /**
     * 添加出租信息
     * @param rentalItem`
     * @param user
     */
    void add(RentalItem rentalItem, User user);

    /**
     * 根据用户填写信息查询是否有重
     * @param rentalItem
     * @return
     */
    boolean selectAllRegion(RentalItem rentalItem);
}
