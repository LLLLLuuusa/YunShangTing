package com.rentalparking.service.mapper;

import com.domain.pojo.RentalItem;
import com.domain.pojo.Status;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface RentalMapper {


    //添加关系
    @Insert("insert into rentalTable(UID,RID) values(#{UID},#{RID})")
    void InsertUIDAndRID(@Param("UID") String UID,@Param("RID") String RID);

    //添加租用时间
    @Insert("insert into rentalTimeTable values(#{RID},#{timeStart},#{timeEnd})")
    void InsertTime(RentalItem rentalItem);

    //添加出租信息
    @Insert("insert into orderTable (RID,idName,region,location,village,price,status) " +
            "values(#{RID},#{idName},#{region},#{location},#{village},#{price},0)")
    void InserRental(RentalItem rentalItem);


    //确认数据是否存在(存在返回false,存在返回true)
    @Select("SELECT COUNT(*) FROM orderTable WHERE (location=#{location} and village=#{village} and region=#{region}) ")
    boolean SelectIsRentall(RentalItem rentalItem);




}
