package com.example.beathub.service;

import com.example.beathub.entity.LikeInfo;
import com.example.beathub.vo.voUserWorkLike;
import com.github.pagehelper.PageInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface LikeService {
    List<voUserWorkLike> findAllLike();
    // pageNum : 当前第几页      PageSize：每一页多少条
    PageInfo<voUserWorkLike> findLikePages(Integer pageNum, Integer pageSize,String workname);
    List<voUserWorkLike> findLikeByName(String workname);
    Integer deleteBylikeid(Integer likeid);
    List<voUserWorkLike> findvideoLike();
    List<voUserWorkLike> findmusicLike();
    List<voUserWorkLike> findscoreLike();
    List<voUserWorkLike> findtextLike();
    Integer insertLike(voUserWorkLike likeinfo);
    Integer deleteLike(String uname, Integer workid);
    List<voUserWorkLike> getLikeCount(Integer workid);
    List<voUserWorkLike> findAllLikeBYNAME(String uname);

}
