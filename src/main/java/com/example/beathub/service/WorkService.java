package com.example.beathub.service;
import com.example.beathub.entity.WorkInfo;
import java.util.List;
import com.example.beathub.vo.voWorkUser;


public interface WorkService {
    Integer deleteBYID(Integer workid);
    Integer updateWork(WorkInfo work);
    List<voWorkUser> findAllWorkAndUser(Integer workid);

    List<voWorkUser> findWorkBYworksort1(String worksort,String workname,String uname,String state);
    List<voWorkUser> findWorkBYworksort2(String worksort,String workname);
    List<voWorkUser> findWorkBYworksort3(String worksort,String workname);
    List<voWorkUser> findWorkBYworksort4(String worksort,String workname);
}
