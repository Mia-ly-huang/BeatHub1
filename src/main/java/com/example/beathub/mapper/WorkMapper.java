package com.example.beathub.mapper;
import com.example.beathub.entity.WorkInfo;
import com.example.beathub.vo.voWorkUser;
import org.apache.ibatis.annotations.*;
import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;


@Mapper
public interface WorkMapper {
    @Select("select work.*,user.uname from workinfo work join userinfo user on work.uid = user.uid where work.workid=#{workid} order by work.create_date desc")
    List<voWorkUser> findAllWorkAndUser(@Param("workid") Integer workid);
    @Select("select work.*,user.uname from workinfo work\n" +
            "            join userinfo user on work.uid = user.uid\n" +
            "            where work.worksort = \"专栏\" and work.workname like '%${workname}%' and work.state like '%${state}%' \n" +
            "            order by work.create_date desc")
    List<voWorkUser> findWorkBYworksort1(@Param("workname") String workname,@Param("state") String state);
    @Select("select work.workid,work.workname,work.create_date,state,user.uname from workinfo work \n" +
            "join userinfo user on work.uid = user.uid \n" +
            "where work.worksort = \"视频\" and work.workname like '%${workname}%' and work.state like '%${state}%'\n" +
            "order by work.workid desc")
    List<voWorkUser> findWorkBYworksort2(@Param("workname") String workname,@Param("state") String state);
    @Select("select work.*,user.uname from workinfo work \n" +
            "join userinfo user on work.uid = user.uid \n" +
            "where work.worksort like \"乐曲\" and work.workname like '%${workname}%' and work.state like '%${state}%'\n" +
            "order by work.workid desc")
    List<voWorkUser> findWorkBYworksort3(@Param("workname") String workname,@Param("state") String state);
    @Select("select work.*,user.uname from workinfo work \n" +
            "join userinfo user on work.uid = user.uid \n" +
            "where work.worksort like \"乐谱\" and work.workname like '%${workname}%' and work.state like '%${state}%'\n" +
            "order by work.workid desc")
    List<voWorkUser> findWorkBYworksort4(@Param("workname") String workname,@Param("state") String state);
    @Delete("delete from workinfo where workid=#{workid}")
    Integer deleteBYID(Integer workid);
    @Update("update WorkInfo set workid=#{workid},workname=#{workname},introduction=#{introduction},worksort=#{worksort},work=#{work},cover=#{cover},state = #{state},create_date=#{create_date} where workid=#{workid}")
    Integer updateWork(WorkInfo work);
    @Select("select create_date,count(*) as workcount from workinfo group by create_date\n" +
            "order by create_date")
    List<WorkInfo> findDateCount();
    @Select("select worksort,count(*) as worksortcount from workinfo group by worksort order by worksort")
    List<WorkInfo> findSortCount();
}


