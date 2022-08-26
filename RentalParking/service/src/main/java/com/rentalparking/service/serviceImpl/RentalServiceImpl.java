package com.rentalparking.service.serviceImpl;

import com.alibaba.dubbo.config.annotation.Service;
import com.domain.pojo.RentalItem;
import com.domain.pojo.Status;
import com.domain.pojo.User;
import com.domain.utils.UuidUtils;
import com.interfaceService.RentalService;
import com.rentalparking.service.mapper.RentalMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service//dubbo
@Transactional
public class RentalServiceImpl implements RentalService {
    @Autowired
    private RentalMapper rentalMapper;

    /**
     * 添加出租信息
     * @param rentalItem
     * @param user
     */
    @Override
    public void add(RentalItem rentalItem, User user) {
        //添加关系表
        rentalItem.setRID(UuidUtils.getID());
        rentalMapper.InsertUIDAndRID(user.getUID(),rentalItem.getRID());

        //添加时间
        rentalMapper.InsertTime(rentalItem);
        //添加出租信息
        rentalMapper.InserRental(rentalItem);
    }

    @Override
    public boolean selectAllRegion(RentalItem rentalItem) {
        return rentalMapper.SelectIsRentall(rentalItem);
    }


}
