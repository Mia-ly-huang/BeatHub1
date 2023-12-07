package com.example.beathub.mapper;

import com.example.beathub.entity.log_info;
import com.example.beathub.vo.voUserWorkComment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

@Mapper
public interface LoginpowerMapper {
@Select("SELECT * FROM log_info")
    List<log_info> findLogInfo();

}