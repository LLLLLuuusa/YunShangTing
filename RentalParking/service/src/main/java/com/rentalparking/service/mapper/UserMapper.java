package com.rentalparking.service.mapper;

import com.domain.pojo.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Mapper
@Repository
public interface UserMapper {
    /**
     * 根据车牌号和密码获取用户数据
     * @param user
     * @return
     */
    @Select("select * from userTable where (licenseNumber=#{licenseNumber} and Password=#{Password})")
    User SelectByNameAndPassword(User user);

    /**
     * 根据车牌号获取用户数据
     * @param user
     * @return
     */
    @Select("select * from userTable where (licenseNumber=#{licenseNumber})")
    User SelectByName(User user);

    /**
     * 修改验证码
     * @param user
     */
    @Insert("insert into userTable (licenseNumber,Password,Email) values (#{licenseNumber},#{Password},#{Email})")
    void InsertByUser(User user);
}
