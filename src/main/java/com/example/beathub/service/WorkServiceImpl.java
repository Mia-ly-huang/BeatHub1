package com.example.beathub.service;
import com.example.beathub.entity.WorkInfo;
import java.util.List;
import com.example.beathub.vo.voWorkUser;
import com.example.beathub.mapper.WorkMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class WorkServiceImpl implements WorkService{
    @Autowired
    private WorkMapper mapper;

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
    public List<voWorkUser> findWorkBYworksort1(String worksort,String workname,String uname,String state) {
        return mapper.findWorkBYworksort1(worksort,workname,uname,state);
    }
    @Override
    public List<voWorkUser> findWorkBYworksort2(String worksort,String workname) {
        return mapper.findWorkBYworksort2(worksort,workname);
    }
    @Override
    public List<voWorkUser> findWorkBYworksort3(String worksort,String workname) {
        return mapper.findWorkBYworksort3(worksort,workname);
    }
    @Override
    public List<voWorkUser> findWorkBYworksort4(String worksort,String workname) {
        return mapper.findWorkBYworksort4(worksort,workname);
    }
}
