package com.example.beathub.mapper;

import com.example.beathub.entity.AdminInfo;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface AdminMapper {

        @Select("select * from admininfo order by create_date desc")
        List<AdminInfo> findAllAdmin();

        @Select("SELECT adminid,adminsort,create_date,phone FROM admininfo WHERE adminid = #{adminid}")
        AdminInfo findAdminBYID(Integer adminid);

        @Delete("DELETE FROM admininfo WHERE adminid = #{adminid }")
        Integer deleteBYID(Integer adminid);

        @Update("update admininfo set adminname = #{adminname},adminsort = #{adminsort},create_date = #{create_date},phone= #{phone} WHERE adminid = #{adminid};")
        Integer updateAdmin(AdminInfo admin);
    }

