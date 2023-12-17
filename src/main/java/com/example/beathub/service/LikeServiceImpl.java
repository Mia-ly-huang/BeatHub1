package com.example.beathub.service;

import com.example.beathub.mapper.LikeMapper;
import com.example.beathub.vo.voUserWorkLike;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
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
    public List<voUserWorkLike> findmusicLike() {
        return mapper.findmusicLike();
    }

    @Override
    public List<voUserWorkLike> findscoreLike() {
        return mapper.findscoreLike();
    }

    @Override
    public List<voUserWorkLike> findtextLike() {
        return mapper.findtextLike();
    }

    @Override
    public Integer insertLike(voUserWorkLike likeinfo) {
        return mapper.insertLike(likeinfo);
    }

    @Override
    public Integer deleteLike(String uname, Integer workid) {
        return mapper.deleteLike(uname, workid);
    }

    @Override
    public List<voUserWorkLike> getLikeCount(Integer workid) {
        return mapper.getLikeCount(workid);
    }

    @Override
    public List<voUserWorkLike> findAllLike() {
        List<voUserWorkLike> allLike = mapper.findAllLike();
        return allLike;
    }

    @Override
    public PageInfo<voUserWorkLike> findLikePages(Integer pageNum, Integer pageSize,String workname) {
        PageHelper.startPage(pageNum,pageSize);
        List<voUserWorkLike> lists = mapper.findLikeByName(workname);
        PageInfo<voUserWorkLike> pageInfo = new PageInfo<>(lists);
        return pageInfo;
    }

    @Override
    public List<voUserWorkLike> findLikeByName(String workname) {
        return mapper.findLikeByName(workname);
    }

    @Override
    public Integer deleteBylikeid(Integer likeid) {
        return mapper.deleteBylikeid(likeid);
    }


    @Override
    public List<voUserWorkLike> findAllLikeBYNAME(String uname) {
        return mapper.findAllLikeBYNAME(uname);
    }


}
