package com.example.beathub.service;
import com.example.beathub.entity.WorkInfo;
import java.util.List;

import com.example.beathub.vo.voTextFire;
import com.example.beathub.vo.voVideoFire;
import com.example.beathub.vo.voScoreFire;
import com.example.beathub.vo.voWorkUser;
import com.github.pagehelper.PageInfo;


public interface WorkService {
    PageInfo<voWorkUser> findVideoPages(Integer pageNum, Integer pageSize, String workname,String state);
    PageInfo<voWorkUser> findMusicPages(Integer pageNum, Integer pageSize, String workname,String state);
    PageInfo<voWorkUser> findScorePages(Integer pageNum, Integer pageSize, String workname,String state);
    PageInfo<voWorkUser> findTextPages(Integer pageNum, Integer pageSize, String workname,String state);


    Integer deleteBYID(Integer workid);
    Integer updateWork(WorkInfo work);
    List<voWorkUser> findAllWorkAndUser(Integer workid);

    List<voWorkUser> findWorkBYworksort1(String workname,String state);
    List<voWorkUser> findWorkBYworksort2(String workname,String state);
    List<voWorkUser> findWorkBYworksort3(String workname,String state);
    List<voWorkUser> findWorkBYworksort4(String workname,String state);
    List<WorkInfo> findDateCount();
    List<WorkInfo> findSortCount();
    List<WorkInfo> findVedioCount();
    List<WorkInfo> findTextCount();
    List<WorkInfo> findScoreCount();
    List<WorkInfo> findMusicCount();
    List<voVideoFire> findVideoFire();

    List<voScoreFire> findScoreFire(String workname);

    List<voVideoFire> findVideolimit();
    List<voVideoFire> findVideoonly(String workname);
    Integer insertWork(voWorkUser worktag);
    List<voVideoFire> findsameVideo(Integer tagid);
    Integer sharecount(Integer workid);
    List<voVideoFire> shareshow(Integer workid);
    List<voScoreFire> findScoreonly(String workname);
    List<voTextFire> findtextonly(String workname);
    List<voTextFire> findtextFire();
    List<voTextFire> findtextcomment();
    List<voTextFire> findtexttime();
    List<voTextFire> findtextfire();
    List<voWorkUser> findWorkState(String uname);
    Integer shensuwork(voWorkUser workid);
    List<voWorkUser> findAllworkfirst(Integer workid);
    Integer reloadwork(voWorkUser work);
}
