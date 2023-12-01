package com.example.beathub.mapper;
import com.example.beathub.entity.WorkInfo;
import com.example.beathub.vo.voWorkUser;
import org.apache.ibatis.annotations.*;
import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface WorkMapper {
    @Select("select * from work_info order by create_date desc")
    List<WorkInfo> findAllWork();
    @Select("select * from workinfo where workid=#{workid}")
    WorkInfo findworkBYID(Integer workid);
    @Select("select work.*,user.uname from work_info work join user_info user on work.uid = user.uid order by work.create_date desc")
    List<voWorkUser> findAllWorkAndUser();
    @Select("select work.*,user.uname from work_info work \n" +
            "join user_info user on work.uid = user.uid \n" +
            "where work.worksort like '%${'专栏'}%'\n" +
            "order by work.create_date desc;")
    List<voWorkUser> findWorkBYworksort1(@Param("worksort") String worksort);
    @Select("select work.*,user.uname from work_info work \n" +
            "join user_info user on work.uid = user.uid \n" +
            "where work.worksort like '%${'视频'}%'\n" +
            "order by work.create_date desc;")
    List<voWorkUser> findWorkBYworksort2(@Param("worksort") String worksort);
    @Select("select work.*,user.uname from work_info work \n" +
            "join user_info user on work.uid = user.uid \n" +
            "where work.worksort like '%${'乐曲'}%'\n" +
            "order by work.create_date desc;")
    List<voWorkUser> findWorkBYworksort3(@Param("worksort") String worksort);
    @Select("select work.*,user.uname from work_info work \n" +
            "join user_info user on work.uid = user.uid \n" +
            "where work.worksort like '%${'乐谱'}%'\n" +
            "order by work.create_date desc;")
    List<voWorkUser> findWorkBYworksort4(@Param("worksort") String worksort);
    @Delete("delete from workinfo where workid=#{workid}")
    Integer deleteBYID(WorkInfo work);
    @Update("update workinfo set workname=#{workname},introduction=#{introduction},worksort=#{worksort},work=#{work},cover=#{cover},state = #{state},creat_date=#{creat_date} where workid=#{workid}")
    Integer updateWork(WorkInfo work);
}
