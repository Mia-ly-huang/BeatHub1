package com.example.beathub.mapper;

import com.example.beathub.vo.voUserWorkCollect;
import com.example.beathub.vo.voUserWorkComment;
import com.example.beathub.vo.voUserWorkLike;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import com.example.beathub.entity.CommentInfo;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper

public interface CommentMapper {
    @Select("select C.cmid,U.uid,W.workid,C.create_date,U.uname\n" +
            "from commentinfo C\n"+
            "join workinfo W on C.workid=W.workid\n" +
            "join userinfo U on C.uid=U.uid\n")
    List<voUserWorkComment> findAllComment();

    @Select("select C.cmid,U.uid,W.workid,U.uname,W.workname,U.phone,C.cmcontent,C.create_date\n" +
            "from commentinfo C\n"+
            "join workinfo W on C.workid=W.workid\n" +
            "join userinfo U on C.uid=U.uid\n" +
            "where U.uname like '%${uname}%' " +
            "ORDER BY cmid")
    List<voUserWorkComment> findCommentByUname(String uname);

    @Delete("DELETE FROM commentinfo WHERE cmid = #{cmid}")
    Integer deleteById(Integer cmid);

    @Select("select W.workid,C.cmid,W.workname,W.worksort,C.create_date,U.uid,U.phone,U.uname,C.cmcontent\n"+
            "from commentinfo C \n"+
            "join workinfo W on C.workid=W.workid\n" +
            "join userinfo U on C.uid = U.uid\n"+
            "where C.cmid= #{cmid} \n")
    List<voUserWorkComment> findCommentById(Integer cmid);

    List<voUserWorkComment> findCommentByName(String uname);
    @Select("SELECT W.workname, COUNT(C.cmid) AS videocount\n"+
            "FROM workinfo W\n"+
            "LEFT JOIN commentinfo C ON W.WorkID = C.WorkID\n"+
            "WHERE W.worksort='视频'\n"+
            "GROUP BY W.worksort, W.workname, W.workid\n"+
            "ORDER BY W.worksort,videocount DESC"
    )
    List<voUserWorkComment> findvideoComment();
    @Select("SELECT W.workname, COUNT(C.cmid) AS musiccount\n"+
            "FROM workinfo W\n"+
            "LEFT JOIN commentinfo C ON W.WorkID = C.WorkID\n"+
            "WHERE W.worksort='乐曲'\n"+
            "GROUP BY W.worksort, W.workname, W.workid\n"+
            "ORDER BY W.worksort,musiccount DESC"
    )
    List<voUserWorkComment> findmusicComment();


    @Select("SELECT W.workname, COUNT(C.cmid) AS textcount\n"+
            "FROM workinfo W\n"+
            "LEFT JOIN commentinfo C ON W.WorkID = C.WorkID\n"+
            "WHERE W.worksort='专栏'\n"+
            "GROUP BY W.worksort, W.workname, W.workid\n"+
            "ORDER BY W.worksort,textcount DESC"
    )
    List<voUserWorkComment> findtextComment();

    @Select("SELECT W.workname, COUNT(C.cmid) AS scorecount\n"+
            "FROM workinfo W\n"+
            "LEFT JOIN commentinfo C ON W.WorkID = C.WorkID\n"+
            "WHERE W.worksort='乐谱'\n"+
            "GROUP BY W.worksort, W.workname, W.workid\n"+
            "ORDER BY W.worksort,scorecount DESC"
    )
    List<voUserWorkComment> findscoreComment();

    @Insert("INSERT INTO commentinfo (uid,workid,cmcontent,create_date) select uid,${workid},'${cmcontent}',SYSDATE() FROM userinfo WHERE uname = '${uname}'")
    Integer insertComment(voUserWorkComment com);

    @Insert("insert into commentinfo(workid,uid,create_date,cmid,cmcontent) values(#{cmid},#{uid},#{cmcontent},#{workid},sysdate());")
    Integer insertcomment(CommentInfo com);


    @Select("select C.cmid,C.cmcontent,U.uid,W.workid,C.create_date,U.uname\n" +
            "from commentinfo C\n"+
            "join workinfo W on C.workid=W.workid\n" +
            "join userinfo U on C.uid=U.uid where W.workid=#{workid} \n")
    List<voUserWorkComment> findonlyComment(String workid);

    @Select("SELECT W.workname, COUNT(C.workid) AS count\n" +
            "FROM workinfo W\n" +
            "LEFT JOIN commentinfo C ON W.workid = C.workid\n" +
            "WHERE W.workid=#{workid}")
    List<voUserWorkComment> getCommentCount(Integer workid);
}
