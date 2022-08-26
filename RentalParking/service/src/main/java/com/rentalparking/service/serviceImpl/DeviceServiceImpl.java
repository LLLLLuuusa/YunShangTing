package com.rentalparking.service.serviceImpl;

import com.alibaba.dubbo.config.annotation.Service;
import com.domain.pojo.Device;
import com.interfaceService.DeviceService;
import com.rentalparking.service.mapper.DeviceMapper;
import org.springframework.beans.factory.annotation.Autowired;

@Service//dubbo
public class DeviceServiceImpl implements DeviceService {
    @Autowired
    private DeviceMapper deviceMapper;

    private Device device=null;

    /***
     * 输入ID和车牌,查询该车牌是否租用了该设备,没有返回null
     * @param idName
     * @param licenseNumber
     * @return
     */
    @Override
    public Device open(String idName, String licenseNumber) {
        try {
            device=deviceMapper.SelectLicenseIsDevice(idName, licenseNumber);
        }catch (Exception e){
            return device;
        }
        return device;
    }
}
