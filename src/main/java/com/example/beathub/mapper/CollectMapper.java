package com.example.beathub.mapper;

import com.example.beathub.entity.CollectInfo;
import com.example.beathub.vo.voUserWorkCollect;
import org.apache.ibatis.annotations.*;
import org.springframework.boot.autoconfigure.integration.IntegrationAutoConfiguration;

import java.util.Collection;
import java.util.List;

@Mapper

public interface CollectMapper{
    @Select("select W.workid,C.collectid,W.workname,W.worksort\n"+
            "from collectinfo C \n"+
            "join workinfo W on C.workid=W.workid\n" +
            "join userinfo U on C.uid = U.uid\n")
    List<voUserWorkCollect>findAllCollect();

   @Select("select W.workid,C.collectid,W.workname,W.worksort,U.uid,C.create_date,U.phone,U.uname\n"+
            "from collectinfo C \n"+
            "join workinfo W on C.workid=W.workid\n" +
            "join userinfo U on C.uid = U.uid\n"+
            "where W.workname LIKE '%${workname}%'\n"+
            "ORDER BY collectid")
   List<voUserWorkCollect> findCollectByName(String workname);

    @Delete(("DELETE FROM collectinfo WHERE  workid= #{workid}"))
    Integer deleteByName(String workname);

    @Select("select W.workid,C.collectid,W.workname,W.worksort,C.create_date,U.uid,U.phone,U.uname\n"+
            "from collectinfo C \n"+
            "join workinfo W on C.workid=W.workid\n" +
            "join userinfo U on C.uid = U.uid\n"+
            "where C.collectid= #{collectid} \n")
    List<voUserWorkCollect> findCollectById(Integer collectid);

    @Select("SELECT W.workname, COUNT(C.collectid) AS videocount\n"+
            "FROM workinfo W\n"+
            "LEFT JOIN collectinfo C ON W.WorkID = C.WorkID\n"+
            "WHERE W.worksort='视频'\n"+
            "GROUP BY W.worksort, W.workname, W.workid\n"+
            "ORDER BY W.worksort,videocount DESC")
    List<voUserWorkCollect> findvideoCollect();

    @Select("SELECT W.workname, COUNT(C.collectid) AS musiccount\n"+
            "FROM workinfo W\n"+
            "LEFT JOIN collectinfo C ON W.WorkID = C.WorkID\n"+
            "WHERE W.worksort='乐曲'\n"+
            "GROUP BY W.worksort, W.workname, W.workid\n"+
            "ORDER BY W.worksort,musiccount DESC")
    List<voUserWorkCollect> findmusicCollect();

    @Select("SELECT W.workname, COUNT(C.collectid) AS textcount\n"+
            "FROM workinfo W\n"+
            "LEFT JOIN collectinfo C ON W.WorkID = C.WorkID\n"+
            "WHERE W.worksort='专栏'\n"+
            "GROUP BY W.worksort, W.workname, W.workid\n"+
            "ORDER BY W.worksort,textcount DESC")
    List<voUserWorkCollect> findtextCollect();

    @Select("SELECT W.workname, COUNT(C.collectid) AS scorecount\n"+
            "FROM workinfo W\n"+
            "LEFT JOIN collectinfo C ON W.WorkID = C.WorkID\n"+
            "WHERE W.worksort='乐谱'\n"+
            "GROUP BY W.worksort, W.workname, W.workid\n"+
            "ORDER BY W.worksort,scorecount DESC")
    List<voUserWorkCollect> findscoreCollect();
    @Insert("INSERT INTO collectinfo (uid,workid,create_date) select uid,${workid},SYSDATE() FROM userinfo WHERE uname = '${uname}'")
    Integer insertcollect(voUserWorkCollect col);

    @Delete("DELETE collectinfo FROM collectinfo \n" +
            "INNER JOIN userinfo ON collectinfo.uid = userinfo.uid \n"+
            "WHERE userinfo.uname= '${username}' AND collectinfo.workid= ${work_id}")
    Integer deleteCollect(@Param("username") String username, @Param("work_id") Integer work_id);

    @Select("select C.uid,W.*,C.collectid,U.uname\n" +
            "from workinfo W\n" +
            "join collectinfo C on C.workid=W.workid\n" +
            "join userinfo U on W.uid = U.uid\n"+
            "where W.worksort= '${worksort}' and C.uid = ${uid} " )
    List<voUserWorkCollect>getUserCollect(@Param("worksort")String worksort,@Param("uid") Integer uid);

}
