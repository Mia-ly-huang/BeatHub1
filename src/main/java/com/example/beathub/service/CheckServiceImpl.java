package com.example.beathub.service;

import com.example.beathub.entity.WorkInfo;
import com.example.beathub.mapper.CheckMapper;
import com.example.beathub.vo.voWorkUser;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CheckServiceImpl implements CheckService{
    @Autowired
    private CheckMapper mapper;

    @Override
    public List<voWorkUser> findAllVideo(String workname) {

        return mapper.findAllVideo(workname);
    }

    @Override
    public List<voWorkUser> findAllScore(String workname) {
        return mapper.findAllScore(workname);
    }

    @Override
    public List<voWorkUser> findAllMusic(String workname) {

        return mapper.findAllMusic(workname);
    }

    @Override
    public List<voWorkUser> findAllText(String workname) {

        return mapper.findAllText(workname);
    }

    @Override
    public Integer updateWork(WorkInfo work) {
        return mapper.updateWork(work);
    }
    @Override
    public WorkInfo getAllWork(Integer workid) {
        return mapper.getAllWork(workid);
    }
    @Override
    public List<WorkInfo> findpassCount() {return  mapper.findpassCount();
    }
    @Override
    public List<WorkInfo> findNopassCount() {return  mapper.findNopassCount();
    }
    @Override
    public List<WorkInfo> findcheckCount() {return  mapper.findcheckCount();
    }

    @Override
    public List<WorkInfo> findNocheckCount() {return  mapper.findNocheckCount();
    }

    @Override
    public PageInfo<voWorkUser> findPageVideo(Integer pageNum, Integer pageSize, String workname) {
        PageHelper.startPage(pageNum,pageSize);
        List<voWorkUser> lists = mapper.findAllVideo(workname);
        PageInfo<voWorkUser> pageInfov = new PageInfo<>(lists);
        return pageInfov;
    }

    @Override
    public PageInfo<voWorkUser> findPageScore(Integer pageNum, Integer pageSize, String workname) {
        PageHelper.startPage(pageNum,pageSize);
        List<voWorkUser> lists = mapper.findAllScore(workname);
        PageInfo<voWorkUser> pageInfos = new PageInfo<>(lists);
        return pageInfos;
    }

    @Override
    public PageInfo<voWorkUser> findPageMusic(Integer pageNum, Integer pageSize, String workname) {
        PageHelper.startPage(pageNum,pageSize);
        List<voWorkUser> lists = mapper.findAllMusic(workname);
        PageInfo<voWorkUser> pageInfom = new PageInfo<>(lists);
        return pageInfom;
    }

    @Override
    public PageInfo<voWorkUser> findPageText(Integer pageNum, Integer pageSize, String workname) {
        PageHelper.startPage(pageNum,pageSize);
        List<voWorkUser> lists = mapper.findAllText(workname);
        PageInfo<voWorkUser> pageInfot = new PageInfo<>(lists);
        return pageInfot;
    }

    @Override
    public List<voWorkUser> feedbackAllMusic(String workname) {
        return mapper.feedbackAllMusic(workname);
    }

    @Override
    public List<voWorkUser> feedbackAllVideo(String workname) {
        return mapper.feedbackAllVideo(workname);
    }

    @Override
    public List<voWorkUser> feedbackAllScore(String workname) {
        return mapper.feedbackAllScore(workname);
    }

    @Override
    public List<voWorkUser> feedbackAllText(String workname) {
        return mapper.feedbackAllText(workname);
    }


}
