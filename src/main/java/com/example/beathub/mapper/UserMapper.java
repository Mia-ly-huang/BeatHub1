package com.example.beathub.mapper;

import com.example.beathub.entity.UserInfo;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper

public interface UserMapper {
    @Select("select * from userinfo  WHERE userinfo.uname like '%${uname}%' order by uid desc \n")
    List<UserInfo> findAllUser(@Param("uname") String uname );

    @Select("SELECT uid,uname,udate,phone,uinterest,upassword,usex FROM userinfo WHERE uid = #{uid}\n")
    UserInfo findUserBYID(Integer uid);

    @Delete("DELETE FROM userinfo WHERE uid = #{uid}")
    Integer deleteBYID(Integer uid);

    @Update("update userinfo set uname = #{uname},upassword = #{upassword},usex = #{usex},uinterest = #{uinterest},udate = #{udate},phone = #{phone} WHERE uid = #{uid};")
    Integer updateUser(UserInfo user);

    @Insert("INSERT INTO userinfo  (uname, upassword, usex, uinterest, udate, phone)\n" +
            " VALUES (#{uname},#{upassword},#{usex},#{uinterest},sysdate(),#{phone})")
    Integer insertUser(UserInfo user);

    @Select("SELECT uid,uname,udate,phone,uinterest,upassword,usex FROM userinfo WHERE uname = '${uname}'\n")
    UserInfo findUserBYNAME(String uname);
}
