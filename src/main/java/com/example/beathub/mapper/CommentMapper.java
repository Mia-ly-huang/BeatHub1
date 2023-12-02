package com.example.beathub.mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import com.example.beathub.entity.CommentInfo;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper

public interface CommentMapper<voUserWorkComment> {
    @Select("select C.cmid,U.uid,W.workid,C.create_date\n" +
            "from commentinfo C\n"+
            "join workinfo W on C.workid=W.workid\n" +
            "join userinfo U on C.uid=U.uid\n")
    List<voUserWorkComment> findAllComment();

    @Select("select C.cmid,U.uid,W.workid,C.create_date\n" +
            "from commentinfo C\n"+
            "join workinfo W on C.workid=W.workid\n" +
            "join userinfo U on C.uid=U.uid\n" +
            "ORDER BY cmid")
    CommentInfo findCommentById(Integer cmid);

    @Delete("DELETE FROM commentinfo WHERE cmid = #{cmid}")
    Integer deleteById(Integer cmid);

}
