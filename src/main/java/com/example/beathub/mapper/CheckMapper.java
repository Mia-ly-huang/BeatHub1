package com.example.beathub.mapper;

import com.example.beathub.entity.WorkInfo;
import com.example.beathub.vo.voWorkUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface CheckMapper {
    @Select("select w.workid,w.create_date,u.uname,w.workname from workinfo w join userinfo u  on w.uid=u.uid where w.worksort='视频' and w.state='待审核' order by uname")
    List<voWorkUser> findAllVideo();
    @Select("select w.workid,w.create_date,u.uname,w.workname from workinfo w join userinfo u  on w.uid=u.uid where w.worksort='乐谱' and w.state='待审核' order by uname")
    List<voWorkUser> findAllScore();
    @Select("select w.workid,w.create_date,u.uname,w.workname from workinfo w join userinfo u  on w.uid=u.uid where w.worksort='乐曲' and w.state='待审核' order by uname")
    List<voWorkUser> findAllMusic();
    @Select("select w.workid,w.create_date,u.uname,w.workname from workinfo w join userinfo u  on w.uid=u.uid where w.worksort='专栏' and w.state='待审核' order by uname")
    List<voWorkUser> findAllText();
    @Update("update workinfo set state=#{state} where workid=#{workid}")
    Integer updateWork(WorkInfo work);
    @Select("select * from workinfo where workid=#{workid}")
    WorkInfo getAllWork(Integer workid);
}
