package com.example.beathub.mapper;

import com.example.beathub.entity.UserInfo;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper

public interface UserMapper {
    @Select("select * from userinfo order by create_date desc")
    List<UserInfo> findAllUser();

    @Select("SELECT uid,uname,udate,phone FROM userinfo WHERE uid = #{uid}")
    UserInfo findUserBYID(Integer uid);

    @Delete("DELETE FROM userinfo WHERE uid = #{uid}")
    Integer deleteBYID(Integer uid);

    @Update("update userinfo set uname = #{uname},upassword = #{upassword},usex = #{usex},uinterest = #{uinterest},udate = #{udate},phone = #{phone} WHERE uid = #{uid};")
    Integer updateUser(UserInfo user);
}
