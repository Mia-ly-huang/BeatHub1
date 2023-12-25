package com.example.beathub.service;

import com.example.beathub.entity.WorkInfo;
import com.example.beathub.vo.voUserWorkCollect;
import com.example.beathub.vo.voWorkUser;
import com.github.pagehelper.PageInfo;

import java.util.List;

public interface CheckService {
    List<voWorkUser> findAllVideo(String workname);
    List<voWorkUser> findAllScore(String workname);
    List<voWorkUser> findAllMusic(String workname);
    List<voWorkUser> findAllText(String workname);
    Integer updateWork(WorkInfo work);
    WorkInfo getAllWork(Integer workid);
    List<WorkInfo> findpassCount();
    List<WorkInfo> findNopassCount();
    List<WorkInfo> findNocheckCount();
    List<WorkInfo> findcheckCount();
    PageInfo<voWorkUser> findPageVideo(Integer pageNum,Integer pageSize,String workname);//pageNum当前第几页，pageSize每页数据**条
    PageInfo<voWorkUser> findPageScore(Integer pageNum,Integer pageSize,String workname);//pageNum当前第几页，pageSize每页数据**条
    PageInfo<voWorkUser> findPageMusic(Integer pageNum,Integer pageSize,String workname);//pageNum当前第几页，pageSize每页数据**条
    PageInfo<voWorkUser> findPageText(Integer pageNum,Integer pageSize,String workname);//pageNum当前第几页，pageSize每页数据**条

    List<voWorkUser> feedbackAllMusic(String workname);
    List<voWorkUser> feedbackAllVideo(String workname);
    List<voWorkUser> feedbackAllScore(String workname);
    List<voWorkUser> feedbackAllText(String workname);

}

