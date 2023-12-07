package com.example.beathub.service;

import com.example.beathub.entity.WorkInfo;
import com.example.beathub.mapper.CheckMapper;
import com.example.beathub.vo.voWorkUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CheckServiceImpl implements CheckService{
    @Autowired
    private CheckMapper mapper;

    @Override
    public List<voWorkUser> findAllVideo() {
        return mapper.findAllVideo();
    }

    @Override
    public List<voWorkUser> findAllScore() {
        return mapper.findAllScore();
    }

    @Override
    public List<voWorkUser> findAllMusic() {
        return mapper.findAllMusic();
    }

    @Override
    public List<voWorkUser> findAllText() {
        return mapper.findAllText();
    }

    @Override
    public Integer updateWork(WorkInfo work) {
        return mapper.updateWork(work);
    }
    @Override
    public WorkInfo getAllWork(Integer workid) {
        return mapper.getAllWork(workid);
    }
    @Override
    public List<WorkInfo> findpassCount() {return  mapper.findpassCount();
    }
    @Override
    public List<WorkInfo> findNopassCount() {return  mapper.findNopassCount();
    }
    @Override
    public List<WorkInfo> findcheckCount() {return  mapper.findcheckCount();
    }
    @Override
    public List<WorkInfo> findNocheckCount() {return  mapper.findNocheckCount();
    }

}
