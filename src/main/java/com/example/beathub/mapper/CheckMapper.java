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
    @Select("select w.workid,w.create_date,u.uname,w.workname,w.beizhu,w.feedback from workinfo w join userinfo u  on w.uid=u.uid where w.worksort='视频' and w.state='待审核' and w.workname like '%${workname}%' order by uname")
    List<voWorkUser> findAllVideo(String workname);
    @Select("select w.workid,w.create_date,u.uname,w.workname,w.beizhu,w.feedback from workinfo w join userinfo u  on w.uid=u.uid where w.worksort='乐谱' and w.state='待审核' and w.workname like '%${workname}%' order by uname")
    List<voWorkUser> findAllScore(String workname);
    @Select("select w.workid,w.create_date,u.uname,w.workname,w.beizhu,w.feedback from workinfo w join userinfo u  on w.uid=u.uid where w.worksort='乐曲' and w.state='待审核' and w.workname like '%${workname}%' order by uname")
    List<voWorkUser> findAllMusic(String workname);
    @Select("select w.workid,w.create_date,u.uname,w.workname,w.beizhu,w.feedback from workinfo w join userinfo u  on w.uid=u.uid where w.worksort='专栏' and w.state='待审核' and w.workname like '%${workname}%' order by uname")
    List<voWorkUser> findAllText(String workname);
    @Update("update workinfo set state=#{state},feedback=#{feedback} where workid=#{workid}")
    Integer updateWork(WorkInfo work);
    @Select("select * from workinfo where workid=#{workid}")
    WorkInfo getAllWork(Integer workid);

    @Select("select state, count(*) as statecount1 from workinfo  where state=\"审核通过\" order by create_date;")
    List<WorkInfo> findpassCount();
    @Select("select state,count(*) as statecount2 from workinfo  where state=\"审核不通过\" order by create_date;")
    List<WorkInfo> findNopassCount();
    @Select("select state,count(*) as statecount3 from workinfo  where state=\"待审核\" order by create_date;")
    List<WorkInfo> findNocheckCount();
    @Select("select count(*) as statecount4 from workinfo  where state like '%${'通'}%' order by create_date;")
    List<WorkInfo> findcheckCount();

    @Select("select w.workid,w.create_date,u.uname,w.workname,w.beizhu,w.feedback from workinfo w join userinfo u  on w.uid=u.uid where w.worksort='视频' and w.state='审核不通过' and w.workname like '%${workname}%' order by uname")
    List<voWorkUser> feedbackAllVideo(String workname);
    @Select("select w.workid,w.create_date,u.uname,w.workname,w.beizhu,w.feedback from workinfo w join userinfo u  on w.uid=u.uid where w.worksort='乐谱' and w.state='审核不通过' and w.workname like '%${workname}%' order by uname")
    List<voWorkUser> feedbackAllScore(String workname);
    @Select("select w.workid,w.create_date,u.uname,w.workname,w.beizhu,w.feedback from workinfo w join userinfo u  on w.uid=u.uid where w.worksort='乐曲' and w.state='审核不通过' and w.workname like '%${workname}%' order by uname")
    List<voWorkUser> feedbackAllMusic(String workname);
    @Select("select w.workid,w.create_date,u.uname,w.workname,w.beizhu,w.feedback from workinfo w join userinfo u  on w.uid=u.uid where w.worksort='专栏' and w.state='审核不通过' and w.workname like '%${workname}%' order by uname")
    List<voWorkUser> feedbackAllText(String workname);
}
