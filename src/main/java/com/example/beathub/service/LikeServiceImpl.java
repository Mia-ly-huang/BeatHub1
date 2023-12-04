package com.example.beathub.service;

import com.example.beathub.mapper.LikeMapper;
import com.example.beathub.vo.voUserWorkLike;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LikeServiceImpl implements LikeService{
    @Autowired
    private LikeMapper mapper;
    @Override
    public List<voUserWorkLike> findvideoLike() {
        return mapper.findvideoLike();
    }

    @Override
    public List<voUserWorkLike> findAllLike() {
        List<voUserWorkLike> allLike = mapper.findAllLike();
        return allLike;
    }

    @Override
    public List<voUserWorkLike> findLikeByName(String workname) {
        return mapper.findLikeByName(workname);
    }

    @Override
    public Integer deleteBylikeid(Integer likeid) {
        return mapper.deleteBylikeid(likeid);
    }


}
