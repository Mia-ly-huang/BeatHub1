package com.example.beathub.mapper;

import com.example.beathub.vo.voUserWorkLike;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper

public interface LikeMapper {
    @Select("SELECT W.workid,U.uname,W.workname,L.likeid,L.create_date,U.phone,W.worksort \n" +
            "FROM likeinfo L \n" +
            "JOIN workinfo W on L.workid = W.workid\n" +
            "join userinfo U on L.uid = U.uid")
    List<voUserWorkLike> findAllLike();

    @Select("SELECT L.likeid,U.uname,W.workname,W.workid,L.create_date,U.phone,W.worksort\n" +
            "FROM likeinfo L \n" +
            "JOIN workinfo W on L.workid = W.workid\n" +
            "join userinfo U on L.uid = U.uid\n" +
            "where W.workname LIKE '%${workname}%'\n" +
            "ORDER BY likeid")
    List<voUserWorkLike> findLikeByName(String workname);


}
