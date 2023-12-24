package com.example.beathub.service;
import com.example.beathub.entity.WorkInfo;
import java.util.List;

import com.example.beathub.vo.voTextFire;
import com.example.beathub.vo.voVideoFire;
import com.example.beathub.vo.voScoreFire;
import com.example.beathub.vo.voWorkUser;
import com.example.beathub.mapper.WorkMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class WorkServiceImpl implements WorkService{
    @Autowired
    private WorkMapper mapper;

    /**
     * 视频分页
     * @param pageNum
     * @param pageSize
     * @param state
     * @param workname
     * @return
     */
    @Override
    public PageInfo<voWorkUser> findVideoPages(Integer pageNum, Integer pageSize, String workname,String state) {
        PageHelper.startPage(pageNum,pageSize);
        List<voWorkUser> lists = mapper.findWorkBYworksort2( workname,state);
        PageInfo<voWorkUser> pageInfo = new PageInfo<>(lists);
        return pageInfo;
    }

    @Override
    public PageInfo<voWorkUser> findMusicPages(Integer pageNum, Integer pageSize, String workname,String state) {
        PageHelper.startPage(pageNum,pageSize);
        List<voWorkUser> lists = mapper.findWorkBYworksort3( workname,state);
        PageInfo<voWorkUser> pageInfo = new PageInfo<>(lists);
        return pageInfo;
    }

    @Override
    public PageInfo<voWorkUser> findScorePages(Integer pageNum, Integer pageSize, String workname,String state) {
        PageHelper.startPage(pageNum,pageSize);
        List<voWorkUser> lists = mapper.findWorkBYworksort4( workname,state);
        PageInfo<voWorkUser> pageInfo = new PageInfo<>(lists);
        return pageInfo;
    }

    @Override
    public PageInfo<voWorkUser> findTextPages(Integer pageNum, Integer pageSize, String workname, String state) {
        PageHelper.startPage(pageNum,pageSize);
        List<voWorkUser> lists = mapper.findWorkBYworksort1(workname,state);
        PageInfo<voWorkUser> pageInfo = new PageInfo<>(lists);
        return pageInfo;
    }

    @Override
        public Integer deleteBYID(Integer workid) {
            return mapper.deleteBYID(workid);
        }
        @Override
        public Integer updateWork(WorkInfo work) {return mapper.updateWork(work);
    }
         @Override
         public List<voWorkUser> findAllWorkAndUser(Integer workid) {
         return mapper.findAllWorkAndUser(workid);
    }
    @Override
    public List<voWorkUser> findWorkBYworksort1(String workname,String state) {
        return mapper.findWorkBYworksort1(workname,state);
    }



    @Override
    public List<voWorkUser> findWorkBYworksort2(String workname,String state) {
        return mapper.findWorkBYworksort2(workname,state);
    }
    @Override
    public List<voWorkUser> findWorkBYworksort3(String workname,String state) {
        return mapper.findWorkBYworksort3(workname,state);
    }
    @Override
    public List<voWorkUser> findWorkBYworksort4(String workname,String state) {
        return mapper.findWorkBYworksort4(workname,state);
    }
    @Override
    public List<WorkInfo> findDateCount() {
        return  mapper.findDateCount();
    }
    @Override
    public List<WorkInfo> findSortCount() {
        return  mapper.findSortCount();
    }
    @Override
    public List<WorkInfo> findVedioCount() {
        return  mapper.findVedioCount();
    }
    @Override
    public List<WorkInfo> findTextCount() {
        return  mapper.findTextCount();
    }
    @Override
    public List<WorkInfo> findScoreCount() {
        return  mapper.findScoreCount();
    }
    @Override
    public List<WorkInfo> findMusicCount() {
        return  mapper.findMusicCount();
    }

    @Override
    public List<voVideoFire> findVideoFire() {
        return mapper.findVideoFire();
    }

    @Override
    public List<voScoreFire> findScoreFire(String workname) {
        return mapper.findScoreFire(workname);
    }
    @Override
    public List<voVideoFire> findVideolimit() {
        return mapper.findVideolimit();
    }

    @Override
    public List<voVideoFire> findVideoonly(String workname) {
        return mapper.findVideoonly(workname);
    }

    @Override
    public Integer insertWork(voWorkUser worktag) {
        return mapper.insertWork(worktag);
    }

    @Override
    public List<voVideoFire> findsameVideo(Integer tagid) {
        return mapper.findsameVideo(tagid);
    }

    @Override
    public Integer sharecount(Integer workid) {
        return mapper.sharecount(workid);
    }

    @Override
    public List<voVideoFire> shareshow(Integer workid) {
        return mapper.shareshow(workid);
    }

    @Override
    public List<voScoreFire> findScoreonly(String workname) {
        return mapper.findScoreonly(workname);
    }

    @Override
    public List<voTextFire> findtextonly(String workname) {
        return mapper.findtextonly(workname);
    }

    @Override
    public List<voTextFire> findtextFire() {
        return mapper.findtextFire();
    }

    @Override
    public List<voTextFire> findtextcomment() {
        return mapper.findtextcomment();
    }

    @Override
    public List<voTextFire> findtexttime() {
        return mapper.findtexttime();
    }

    @Override
    public List<voTextFire> findtextfire() {
        return mapper.findtextfire();
    }

    @Override
    public List<voWorkUser> findWorkState(String uname) {
        return mapper.findWorkState(uname);
    }

    @Override
    public Integer shensuwork(voWorkUser workid) {
        return mapper.shensuwork(workid);
    }

    @Override
    public List<voWorkUser> findAllworkfirst(Integer workid) {
        return mapper.findAllworkfirst(workid);
    }

    @Override
    public Integer reloadwork(voWorkUser work) {
        return mapper.reloadwork(work);
    }

}
