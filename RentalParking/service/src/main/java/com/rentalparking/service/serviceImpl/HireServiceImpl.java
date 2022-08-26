package com.rentalparking.service.serviceImpl;

import com.alibaba.dubbo.config.annotation.Service;
import com.domain.pojo.HireItem;
import com.domain.pojo.RentalItem;
import com.domain.pojo.Status;
import com.domain.pojo.User;
import com.domain.utils.UuidUtils;
import com.interfaceService.HireService;
import com.rentalparking.service.mapper.HireMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service//dubbo
@Transactional
public class HireServiceImpl implements HireService {
    @Autowired
    private HireMapper hireMapper;

    /**
     * 添加出租信息
     */
    @Override
    public void add(HireItem hireItem, User user,Status status) {
        hireItem.setHID(UuidUtils.getID());
        System.out.println(status.getRID());
        System.out.println(user);
        System.out.println(hireItem);
        //添加关系表
        hireMapper.InsertUIDAndRID(user.getUID(),hireItem.getHID());

        //添加租用信息(开始时间,结束时间,商单ID)
        hireMapper.InsertTime(hireItem);

        //添加租用信息信息
        hireMapper.UpdateRental(hireItem.getHID(),status.getRID());
    }

    /**
     * 验证商单是否存在
     */
    @Override
    public Status isRental(HireItem hireItem) {
        //根据用户输入的表单，向数据库查询商单
        return hireMapper.SelectStatus(hireItem);
    }

    /**
     * 显示小区信息
     * @param hireItem
     * @return
     */
    @Override
    public List<String> showVillage(HireItem hireItem) {
        return hireMapper.SelectVillageByLocation(hireItem);
    }

    /**
     * 显示车位信息
     * @param hireItem
     * @return
     */
    @Override
    public List<String> showRegion(HireItem hireItem) {
        return hireMapper.SelectRegionByVillage(hireItem);
    }

    /**
     * 显示状态
     * @param hireItem
     * @return
     */
    @Override
    public Status showStatus(HireItem hireItem) {
        //查询未被使用的车位信息
        return hireMapper.SelectStatus(hireItem);
    }
}
