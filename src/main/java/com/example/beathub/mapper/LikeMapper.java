package com.example.beathub.mapper;

import com.example.beathub.entity.LikeInfo;
import com.example.beathub.vo.voUserWorkLike;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper

public interface LikeMapper {
    /**
     * 专栏点赞排名
     *
     * @return
     */
    @Select("SELECT W.workname, COUNT(C.workid) AS textcount\n" +
            "FROM workinfo W\n" +
            "LEFT JOIN likeinfo C ON W.WorkID = C.WorkID\n" +
            "WHERE W.worksort='专栏'\n" +
            "GROUP BY W.worksort, W.workname, W.workid\n" +
            "ORDER BY W.worksort,textcount DESC")
    List<voUserWorkLike> findtextLike();

    /**
     * 视频点赞排名
     *
     * @return
     */
    @Select("SELECT W.workname, COUNT(C.workid) AS videocount\n" +
            "FROM workinfo W\n" +
            "LEFT JOIN likeinfo C ON W.WorkID = C.WorkID\n" +
            "WHERE W.worksort='视频'\n" +
            "GROUP BY W.worksort, W.workname, W.workid\n" +
            "ORDER BY W.worksort,videocount DESC")
    List<voUserWorkLike> findvideoLike();

    /**
     * 乐曲点赞排名
     *
     * @return
     */
    @Select("SELECT W.workname, COUNT(C.workid) AS musiccount\n" +
            "FROM workinfo W\n" +
            "LEFT JOIN likeinfo C ON W.WorkID = C.WorkID\n" +
            "WHERE W.worksort='乐曲'\n" +
            "GROUP BY W.worksort, W.workname, W.workid\n" +
            "ORDER BY W.worksort,musiccount DESC")
    List<voUserWorkLike> findmusicLike();

    /**
     * 乐谱点赞排名
     *
     * @return
     */
    @Select("SELECT W.workname, COUNT(C.workid) AS scorecount\n" +
            "FROM workinfo W\n" +
            "LEFT JOIN likeinfo C ON W.WorkID = C.WorkID\n" +
            "WHERE W.worksort='乐谱'\n" +
            "GROUP BY W.worksort, W.workname, W.workid\n" +
            "ORDER BY W.worksort,scorecount DESC")
    List<voUserWorkLike> findscoreLike();

    /**
     * 查找所有作品，但没用
     *
     * @return
     */

    @Select("SELECT W.workid,U.uname,W.workname,L.likeid,L.create_date,U.phone,W.worksort \n" +
            "FROM likeinfo L \n" +
            "JOIN workinfo W on L.workid = W.workid\n" +
            "join userinfo U on L.uid = U.uid")
    List<voUserWorkLike> findAllLike();

    /**
     * 显示所有作品并查询
     *
     * @param workname
     * @return
     */
    @Select("SELECT L.likeid,U.uname,W.workname,W.workid,L.create_date,U.phone,W.worksort\n" +
            "FROM likeinfo L \n" +
            "JOIN workinfo W on L.workid = W.workid\n" +
            "join userinfo U on L.uid = U.uid\n" +
            "where W.workname LIKE '%${workname}%'\n" +
            "ORDER BY likeid")
    List<voUserWorkLike> findLikeByName(String workname);

    @Delete("DELETE from likeinfo WHERE likeid = #{likeid}")
    Integer deleteBylikeid(Integer likeid);

    /**
     * 给作品点赞（用户）
     *
     * @param likeinfo
     * @return
     */
    @Insert("INSERT INTO likeinfo (uid,workid,create_date) select uid,${workid},SYSDATE() FROM userinfo WHERE uname = '${uname}'")
    Integer insertLike(voUserWorkLike likeinfo);

    /**
     * 作品取消点赞（用户）
     *
     * @param uname
     * @param workid
     * @return
     */
    @Delete("DELETE likeinfo FROM likeinfo INNER JOIN userinfo ON likeinfo.uid = userinfo.uid WHERE userinfo.uname = '${uname}' AND likeinfo.workid = ${workid}\n")
    Integer deleteLike(@Param("uname") String uname, @Param("workid") Integer workid);

    /**
     * 某单个视频点赞数量（用户）
     *
     * @return
     */
    @Select("SELECT W.workname, COUNT(L.workid) AS count\n" +
            "FROM workinfo W\n" +
            "LEFT JOIN likeinfo L ON W.workid = L.workid\n" +
            "WHERE W.workid=#{workid}")
    List<voUserWorkLike> getLikeCount(Integer workid);

    /**
     * 查找所有作品，但没用
     *
     * @return
     */

    @Select("SELECT W.workid,U.uname,W.workname,L.likeid,L.create_date,U.phone,W.worksort \n" +
            "FROM likeinfo L \n" +
            "JOIN workinfo W on L.workid = W.workid\n" +
            "join userinfo U on L.uid = U.uid\n" +
            "where U.uname=#{uname}")
    List<voUserWorkLike> findAllLikeBYNAME(String uname);
}
