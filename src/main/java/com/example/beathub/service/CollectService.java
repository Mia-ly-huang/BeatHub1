package com.example.beathub.service;

import com.example.beathub.entity.CollectInfo;
import com.example.beathub.vo.voUserWorkCollect;
import com.example.beathub.vo.voUserWorkComment;
import com.github.pagehelper.PageInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CollectService {



    List<voUserWorkCollect> findAllCollect();
    List<voUserWorkCollect> findCollectByName(String workname);

    Integer deletaByName(String workname);

    List<voUserWorkCollect> findCollectById(Integer collectid);

    //    pageNum：当前是第几页，pageSize：每一页展示多少条数据
    PageInfo<voUserWorkCollect> findCollectPages(Integer pageNum, Integer pageSize, String workname);
    List<voUserWorkCollect> findvideoCollect();
    List<voUserWorkCollect> findmusicCollect();
    List<voUserWorkCollect> findtextCollect();
    List<voUserWorkCollect> findscoreCollect();
    Integer insertcollect(voUserWorkCollect col);
    Integer deleteCollect(String uname,Integer workid);
    List<voUserWorkCollect>getUserCollect(String worksort, Integer uid);
}
