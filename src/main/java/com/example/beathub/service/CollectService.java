package com.example.beathub.service;

import com.example.beathub.vo.voUserWorkCollect;
import com.example.beathub.vo.voUserWorkComment;

import java.util.List;

public interface CollectService {
    List<voUserWorkCollect> findAllCollect();
    List<voUserWorkCollect> findCollectByName(String workname);

    Integer deletaByName(String workname);

    List<voUserWorkCollect> findCollectById(Integer collectid);
}
