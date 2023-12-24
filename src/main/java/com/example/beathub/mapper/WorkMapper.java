package com.example.beathub.mapper;
import com.example.beathub.entity.WorkInfo;
import com.example.beathub.vo.*;
import org.apache.ibatis.annotations.*;
import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;


@Mapper
public interface WorkMapper {
    @Select("select work.*,user.uname,user.phone from workinfo work join userinfo user on work.uid = user.uid where work.workid=#{workid} order by work.create_date desc")
    List<voWorkUser> findAllWorkAndUser(@Param("workid") Integer workid);

    @Select("select work.*,user.uname from workinfo work\n" +
            "            join userinfo user on work.uid = user.uid\n" +
            "            where work.worksort = \"专栏\" and work.workname like '%${workname}%' and work.state like '%${state}%' \n" +
            "            order by work.create_date desc")
    List<voWorkUser> findWorkBYworksort1(@Param("workname") String workname, @Param("state") String state);

    @Select("select work.workid,work.workname,work.create_date,state,user.uname from workinfo work \n" +
            "join userinfo user on work.uid = user.uid \n" +
            "where work.worksort = \"视频\" and work.workname like '%${workname}%' and work.state like '%${state}%'\n" +
            "order by work.workid desc")
    List<voWorkUser> findWorkBYworksort2(@Param("workname") String workname, @Param("state") String state);

    @Select("select work.*,user.uname from workinfo work \n" +
            "join userinfo user on work.uid = user.uid \n" +
            "where work.worksort = \"乐曲\" and work.workname like '%${workname}%' and work.state like '%${state}%'\n" +
            "order by work.workid desc")
    List<voWorkUser> findWorkBYworksort3(@Param("workname") String workname, @Param("state") String state);

    @Select("select work.*,user.uname from workinfo work \n" +
            "join userinfo user on work.uid = user.uid \n" +
            "where work.worksort = \"乐谱\" and work.workname like '%${workname}%' and work.state like '%${state}%'\n" +
            "order by work.workid desc")
    List<voWorkUser> findWorkBYworksort4(@Param("workname") String workname, @Param("state") String state);

    @Delete("delete from workinfo where workid=#{workid}")
    Integer deleteBYID(Integer workid);

    @Update("update WorkInfo set workid=#{workid},workname=#{workname},introduction=#{introduction},worksort=#{worksort},work=#{work},cover=#{cover},state = #{state},create_date=#{create_date} where workid=#{workid}")
    Integer updateWork(WorkInfo work);

    @Select("select create_date,count(*) as workcount from workinfo group by create_date\n" +
            "order by create_date")
    List<WorkInfo> findDateCount();

    @Select("select worksort,count(*) as worksortcount from workinfo group by worksort order by worksort")
    List<WorkInfo> findSortCount();

    @Select("select create_date,count(*) as vediocount from workinfo where worksort = '视频' group by create_date order by create_date")
    List<WorkInfo> findVedioCount();

    @Select("select create_date,count(*) as textcount from workinfo where worksort = '专栏' group by create_date order by create_date")
    List<WorkInfo> findTextCount();

    @Select("select create_date,count(*) as scorecount from workinfo where worksort = '乐谱' group by create_date order by create_date")
    List<WorkInfo> findScoreCount();

    @Select("select create_date,count(*) as musiccount from workinfo where worksort = '乐曲' group by create_date order by create_date")
    List<WorkInfo> findMusicCount();
    @Select("SELECT w.*, COUNT(l.workid) AS fire, u.uname FROM userinfo u INNER JOIN workinfo w ON w.uid = u.uid left JOIN likeinfo l ON w.workid = l.workid where state='审核通过' and worksort='视频' GROUP BY w.workid order by fire desc limit 32")
    List<voVideoFire> findVideoFire();
    @Select("SELECT w.*, COUNT(l.workid) AS fire, u.uname FROM userinfo u INNER JOIN workinfo w ON w.uid = u.uid left JOIN likeinfo l ON w.workid = l.workid where state='审核通过' and worksort='视频' GROUP BY w.workid order by fire desc limit 6")
    List<voVideoFire> findVideolimit();
    @Select("SELECT w.*, COUNT(l.workid) AS fire,u.uname FROM userinfo u INNER JOIN workinfo w ON w.uid = u.uid left JOIN likeinfo l ON w.workid = l.workid left join tag t ON t.tagid=w.tagid where state='审核通过' and worksort='视频' and(w.workname like '%${workname}%' or u.uname like '%${workname}%' or t.tagname like '%${workname}%') GROUP BY w.workid order by fire desc limit 40")
    List<voVideoFire> findVideoonly(String workname);
    @Select("SELECT w.*,u.uname, COUNT(*) AS fire, w.workname FROM workinfo w INNER JOIN userinfo u ON u.uid = w.uid left JOIN tag t ON t.tagid = w.tagid where W.workname LIKE '%${workname}%'  and state='审核通过' and worksort='乐谱' GROUP BY w.workid order by fire desc limit 32")
    List<voScoreFire> findScoreFire(String workname);

    /**
     * 作品投稿（用户）
     * @param worktag
     * @return
     */
    @Insert("\tINSERT INTO workinfo (uid, create_date, workname, introduction, worksort, work, cover,state,tagid)\n" +
            "SELECT \n" +
            "    U.uid,\n" +
            "    SYSDATE(),\n" +
            "    '${workname}',\n" +
            "    '${introduction}',\n" +
            "    '${worksort}',\n" +
            "    '${work}',\n" +
            "    '${cover}',\n" +
            "\t\t'待审核',\n" +
            "    T.tagid\n" +
            "FROM \n" +
            "    userinfo U\n" +
            "INNER JOIN \n" +
            "    tag T ON U.uname = '${uname}' AND T.tagname = '${tagname}' ")
    Integer insertWork(voWorkUser worktag);

    @Select("SELECT w.*, COUNT(l.workid) AS fire,u.uname FROM userinfo u INNER JOIN workinfo w ON w.uid = u.uid left JOIN likeinfo l ON w.workid = l.workid where state='审核通过' and worksort='视频' and tagid like '%${tagid}%' GROUP BY w.workid order by fire desc limit 4")
    List<voVideoFire> findsameVideo(Integer tagid);

    @Update("update  workinfo SET sharecount = sharecount + 1 WHERE workid =#{workid}")
    Integer sharecount(Integer workid);
    @Select("select workname, sharecount from workinfo where workid=#{workid}")
    List<voVideoFire> shareshow(Integer workid);
    @Select("SELECT w.*, COUNT(l.workid) AS fire,u.uname FROM userinfo u INNER JOIN workinfo w ON w.uid = u.uid left JOIN likeinfo l ON w.workid = l.workid left join tag t ON t.tagid=w.tagid where state='审核通过' and worksort='乐谱' and(w.workname like '%${workname}%' or u.uname like '%${workname}%' or t.tagname like '%${workname}%') GROUP BY w.workid order by fire desc limit 40")
    List<voScoreFire> findScoreonly(String workname);
    @Select("SELECT w.*, COUNT(l.workid) AS fire,u.uname FROM userinfo u INNER JOIN workinfo w ON w.uid = u.uid left JOIN likeinfo l ON w.workid = l.workid left join tag t ON t.tagid=w.tagid where state='审核通过' and worksort='专栏' and(w.workname like '%${workname}%' or u.uname like '%${workname}%' or t.tagname like '%${workname}%') GROUP BY w.workid order by fire desc limit 25")
    List<voTextFire> findtextonly(String workname);
    @Select("SELECT w.*, COUNT(l.workid) AS fire, u.uname FROM userinfo u INNER JOIN workinfo w ON w.uid = u.uid left JOIN likeinfo l ON w.workid = l.workid where state='审核通过' and worksort='专栏' GROUP BY w.workid order by fire desc limit 25")
    List<voTextFire> findtextFire();
    @Select("SELECT w.*, COUNT(c.workid) AS fire, u.uname FROM userinfo u INNER JOIN workinfo w ON w.uid = u.uid left JOIN commentinfo c ON w.workid = c.workid where state='审核通过' and worksort='专栏' GROUP BY w.workid order by fire desc limit 8")
    List<voTextFire> findtextcomment();
    @Select("SELECT w.*, COUNT(c.workid) AS fire, u.uname FROM userinfo u INNER JOIN workinfo w ON w.uid = u.uid left JOIN commentinfo c ON w.workid = c.workid where state='审核通过' and worksort='专栏' GROUP BY w.workid order by w.create_date desc limit 8")
    List<voTextFire> findtexttime();
    @Select("SELECT w.*, COUNT(l.workid) AS fire, u.uname FROM userinfo u INNER JOIN workinfo w ON w.uid = u.uid left JOIN likeinfo l ON w.workid = l.workid where state='审核通过' and worksort='专栏' GROUP BY w.workid order by fire desc limit 8")
    List<voTextFire> findtextfire();
    @Select("select * from workinfo w inner join userinfo u where w.uid=u.uid and uname=#{uname}")
    List<voWorkUser> findWorkState(String uname);
    @Update("UPDATE workinfo w INNER JOIN userinfo u ON w.uid = u.uid SET w.beizhu = #{beizhu}, u.phone = #{phone} where workid=#{workid};")
    Integer shensuwork(voWorkUser workid);
    @Select("select * from workinfo w inner join userinfo u on w.uid=u.uid inner join tag t on w.tagid=t.tagid where w.workid=#{workid}")
    List<voWorkUser> findAllworkfirst(Integer workid);
    @Update("UPDATE workinfo w INNER JOIN userinfo u ON w.uid = u.uid inner join tag t on t.tagid=w.tagid SET w.workname = #{workname},w.introduction = #{introduction},w.work='${work}',w.tagid = (SELECT tagid FROM tag WHERE tagname =#{tagname}),w.state='待审核' where w.workid=#{workid} AND EXISTS (SELECT 1 FROM tag WHERE tagname = #{tagname});")
    Integer reloadwork(voWorkUser work);
}
