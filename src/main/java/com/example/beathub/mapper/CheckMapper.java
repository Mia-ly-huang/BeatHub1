package com.example.beathub.mapper;

import com.example.beathub.vo.voWorkUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CheckMapper {
    @Select("select w.create_date,u.uname,w.workname from workinfo w join userinfo u  on w.uid=u.uid where w.worksort=#{worksort} order by uname")
    List<voWorkUser>findAllWork(String worksort);
}
