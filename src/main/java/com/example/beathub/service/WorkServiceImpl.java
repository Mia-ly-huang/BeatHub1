package com.example.beathub.service;
import com.example.beathub.entity.WorkInfo;

import java.util.ArrayList;
import java.util.List;
import com.example.beathub.vo.voWorkUser;
import com.example.beathub.mapper.WorkMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

@Service
public class WorkServiceImpl implements WorkService{
    @Autowired
    private WorkMapper mapper;

        @Override
        public WorkInfo findworkBYID(Integer workid) {
            WorkInfo info =mapper.findworkBYID(workid);
            return info;
        }

        @Override
        public Integer deleteBYID(WorkInfo workid) {
            return mapper.deleteBYID(workid);
        }
        @Override
        public Integer updateWork(WorkInfo work) {
        return mapper.updateWork(work);
    }
         @Override
         public List<voWorkUser> findAllWorkAndUser() {
         return mapper.findAllWorkAndUser();
    }
    @Override
    public List<voWorkUser> findWorkBYworksort1(String worksort) {
        return mapper.findWorkBYworksort1(worksort);
    }
    @Override
    public List<voWorkUser> findWorkBYworksort2(String worksort) {
        return mapper.findWorkBYworksort2(worksort);
    }
    @Override
    public List<voWorkUser> findWorkBYworksort3(String worksort) {
        return mapper.findWorkBYworksort3(worksort);
    }
    @Override
    public List<voWorkUser> findWorkBYworksort4(String worksort) {
        return mapper.findWorkBYworksort4(worksort);
    }
}
