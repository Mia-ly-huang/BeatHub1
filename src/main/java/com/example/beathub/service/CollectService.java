package com.example.beathub.service;

import com.example.beathub.entity.CollectInfo;
import com.example.beathub.mapper.voUserWorkCollect;

import java.util.List;

public interface CollectService {
    List<voUserWorkCollect>findAllCollect();
    List<CollectInfo> findLikeByName(String workname);
}
