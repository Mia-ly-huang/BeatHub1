package com.example.beathub.service;

import com.example.beathub.entity.CollectInfo;
import com.example.beathub.mapper.CollectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CollectServiceImpl implements CollectService{
    @Autowired
    private CollectMapper mapper;

    @Override
    public List<CollectInfo> findAllCollect() {
        List<CollectInfo> allCollect = mapper.findAllCollect();
        return allCollect;
    }

    @Override
    public CollectInfo findCollectByName(String workname) {
        return (CollectInfo) mapper.findCollectByName(workname);
    }

    @Override
    public Integer deletaByName(String workname) {
        return mapper.deleteByName(workname);
    }

}
