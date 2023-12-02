package com.example.beathub.service;

import com.example.beathub.entity.CollectInfo;

import java.util.List;

public interface CollectService {
    List<CollectInfo>findAllCollect();
   CollectInfo findCollectByName(String workname);

    Integer deletaByName(String workname);
}
