package com.rentalparking.service.mapper;

import com.domain.pojo.HireItem;
import com.domain.pojo.RentalItem;
import com.domain.pojo.Status;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;

import java.util.List;
@Mapper
@Repository
public interface HireMapper {
    //显示小区信息we`
    @Select("SELECT distinct village FROM orderTable WHERE location=#{location}")
    List<String> SelectVillageByLocation(HireItem hireItem);

    //显示车位信息
    @Select("SELECT region FROM orderTable WHERE village=#{village} AND location=#{location} AND status=0")
    List<String> SelectRegionByVillage(HireItem hireItem);

    //查询车位状态
    @Select("SELECT o.RID,RtimeStart,RtimeEnd,price,status FROM orderTable o,rentalTimeTable rt " +
            "WHERE location=#{location} AND village=#{village} AND region=#{region} AND o.RID=rt.RID")
    Status SelectStatus(HireItem hireItem);

    //添加关系
    @Insert("insert into hireTable(UID,HID) values(#{UID},#{HID})")
    void InsertUIDAndRID(@Param("UID") String UID,@Param("HID") String HID);

    //添加租用时间
    @Insert("insert into hireTimeTable values(#{HID},#{timeStart},#{timeEnd})")
    void InsertTime(HireItem hireItem);

    //改变出租信息,添加租用信息
    @Update("Update orderTable set HID=#{HID},status=1 where (RID=#{RID})")
    void UpdateRental(@Param("HID")String HID,@Param("RID")String RID);
}
