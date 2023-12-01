package com.example.beathub.mapper;

import com.example.beathub.vo.voUserWorkLike;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper

public interface LikeMapper {
    @Select("SELECT W.workid,U.uname,W.workname,L.likeid,L.create_date\n" +
            "FROM likeinfo L \n" +
            "JOIN workinfo W on L.workid = W.workid\n" +
            "join userinfo U on L.uid = U.uid")
    List<voUserWorkLike> findAllLike();

}
