package com.example.beathub.service;

import com.example.beathub.vo.voUserWorkLike;
import com.github.pagehelper.PageInfo;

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


}
