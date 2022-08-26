package com.rentalparking.service.mapper;


import com.domain.pojo.Device;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface DeviceMapper {
    //查询车牌是否租用设备
    @Select("SELECT licenseNumber,idName,HtimeStart,HtimeEnd " +
            "FROM userTable u ,orderTable o ,hireTable h , hireTimeTable ht " +
            "WHERE o.HID=h.HID AND h.UID=u.UID AND h.HID=ht.HID AND STATUS=1 AND " +
            "idName=#{idName} AND licenseNumber=#{licenseNumber}")
    Device SelectLicenseIsDevice(@Param("idName") String idName, @Param("licenseNumber") String licenseNumber);
}
