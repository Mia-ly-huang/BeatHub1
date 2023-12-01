package com.example.beathub.service;

import com.example.beathub.entity.CollectInfo;
import com.example.beathub.mapper.CollectMapper;
import com.example.beathub.mapper.voUserWorkCollect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CollectServiceImpl implements CollectService{
    @Autowired
    private CollectMapper mapper;

    @Override
    public List<voUserWorkCollect> findAllCollect() {
        List<voUserWorkCollect> allCollect = mapper.findAllCollect();
        return allCollect;
    }

    @Override
    public List<CollectInfo> findLikeByName(String workname) {
        return mapper.findCollectByName(workname);
    }
}
