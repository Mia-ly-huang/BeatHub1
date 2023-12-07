package com.example.beathub.service;

import com.example.beathub.entity.WorkInfo;
import com.example.beathub.vo.voWorkUser;

import java.util.List;

public interface CheckService {
    List<voWorkUser> findAllVideo();
    List<voWorkUser> findAllScore();
    List<voWorkUser> findAllMusic();
    List<voWorkUser> findAllText();
    Integer updateWork(WorkInfo work);
    WorkInfo getAllWork(Integer workid);
    List<WorkInfo> findpassCount();
    List<WorkInfo> findNopassCount();
    List<WorkInfo> findNocheckCount();
    List<WorkInfo> findcheckCount();
}

