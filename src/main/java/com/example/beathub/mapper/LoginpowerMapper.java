package com.example.beathub.mapper;

import com.example.beathub.entity.AdminInfo;
import com.example.beathub.entity.log_info;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface LoginpowerMapper {
@Select("SELECT * FROM log_info")
    List<log_info> findLogInfo();

@Select("select adminname,password,adminsort from admininfo where adminname=#{adminname}")
    List<AdminInfo> findLoginInfo(String adminname);

}