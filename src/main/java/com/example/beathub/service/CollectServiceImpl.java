package com.example.beathub.service;

import com.example.beathub.entity.CollectInfo;
import com.example.beathub.mapper.CollectMapper;
import com.example.beathub.vo.voUserWorkCollect;
import com.example.beathub.vo.voUserWorkLike;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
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

    @Override
    public PageInfo<voUserWorkCollect> findCollectPages(Integer pageNum, Integer pageSize, String workname) {
        PageHelper.startPage(pageNum,pageSize);
        List<voUserWorkCollect> lists = mapper.findCollectByName(workname);
        PageInfo<voUserWorkCollect> pageInfo = new PageInfo<>(lists);
        return pageInfo;

    }

    @Override
    public List<voUserWorkCollect> findvideoCollect() {
        return mapper.findvideoCollect();
    }

    @Override
    public List<voUserWorkCollect> findmusicCollect() {
        return mapper.findmusicCollect();
    }

    @Override
    public List<voUserWorkCollect> findtextCollect() {
        return mapper.findtextCollect();
    }

    @Override
    public List<voUserWorkCollect> findscoreCollect() {
        return mapper.findscoreCollect();
    }

    @Override
    public Integer insertcollect(voUserWorkCollect col) {
        return mapper.insertcollect(col);
    }

    @Override
    public Integer deleteCollect(String uname, Integer workid) {
        return mapper.deleteCollect(uname,workid);
    }

    @Override
    public List<voUserWorkCollect> getUserCollect(String worksort, Integer uid) {
        return mapper.getUserCollect(worksort,uid);
    }


}
