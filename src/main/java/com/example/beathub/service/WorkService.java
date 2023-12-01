package com.example.beathub.service;
import com.example.beathub.entity.WorkInfo;
import java.util.List;
import com.example.beathub.vo.voWorkUser;


public interface WorkService {
    List<WorkInfo> findAllWork();
    WorkInfo findworkBYID(Integer workid);
    Integer deleteBYID(WorkInfo workid);
    Integer updateWork(WorkInfo work);
    List<voWorkUser> findAllWorkAndUser();

    List<voWorkUser> findWorkBYworksort1(String worksort);
    List<voWorkUser> findWorkBYworksort2(String worksort);
    List<voWorkUser> findWorkBYworksort3(String worksort);
    List<voWorkUser> findWorkBYworksort4(String worksort);

}
