package com.example.beathub.service;

import com.example.beathub.mapper.CollectMapper;
import com.example.beathub.vo.voUserWorkCollect;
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
    public List<voUserWorkCollect> findCollectByName(String workname) {
        return mapper.findCollectByName(workname);
    }

    @Override
    public Integer deletaByName(String workname) {
        return mapper.deleteByName(workname);
    }

    @Override
    public List<voUserWorkCollect> findCollectById(Integer collectid) {
        return mapper.findCollectById(collectid);
    }


}
