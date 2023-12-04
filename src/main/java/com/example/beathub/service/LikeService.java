package com.example.beathub.service;

import com.example.beathub.vo.voUserWorkLike;

import java.util.List;

public interface LikeService {
    List<voUserWorkLike> findAllLike();
    List<voUserWorkLike> findLikeByName(String workname);
    Integer deleteBylikeid(Integer likeid);
    List<voUserWorkLike> findvideoLike();
}
