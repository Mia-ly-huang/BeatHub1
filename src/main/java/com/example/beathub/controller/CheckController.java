package com.example.beathub.controller;

import com.example.beathub.entity.WorkInfo;
import com.example.beathub.service.CheckService;
import com.example.beathub.vo.voWorkUser;
import org.apache.ibatis.annotations.Update;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("check")
@CrossOrigin
public class CheckController {
    @Autowired
    private CheckService service;
    /**
     * 返回所有选定分类作品信息 http://localhost:8080/check
     */
    @GetMapping("/video")
    public List<voWorkUser> findAllVideo(){
        return service.findAllVideo();
    }
    @GetMapping("/score")
    public List<voWorkUser> findAllScore(){
        return service.findAllScore();
    }
    @GetMapping("/music")
    public List<voWorkUser> findAllMusic(){
        return service.findAllMusic();
    }
    @GetMapping("/text")
    public List<voWorkUser> findAllText(){
        return service.findAllText();
    }

    /**
     * 修改审核作品审核信息：http://localhost:8080/check/pass
     * */
    @PostMapping("/pass")
    public Integer updateWork(@RequestBody WorkInfo work){
        return service.updateWork(work);
    }

    /**根据主键编号查询作品信息：http://localhost:8080/check/get/#{workid}
     * @param workid
     * @return
     */
    @GetMapping("/get/{workid}")
    public WorkInfo getAllWork(@PathVariable("workid") Integer workid){//path地址中的id参数传给workid
        return service.getAllWork(workid);
    }

    /**根据状态查询作品信息：http://localhost:8080/check/passcount
     * @return
     */
    @GetMapping("/passcount")
    public List<WorkInfo> findpassCount(){return service.findpassCount();
    }
    /**根据状态查询作品信息：http://localhost:8080/check/nopasscount
     * @return
     */
    @GetMapping("/nopasscount")
    public List<WorkInfo> findNopassCount(){return service.findNopassCount();
    }
    /**根据状态查询作品信息：http://localhost:8080/check/checkcount
     * @return
     */
    @GetMapping("/checkcount")
    public List<WorkInfo> findcheckCount(){return service.findcheckCount();
    }
    /**根据状态查询作品信息：http://localhost:8080/check/nocheckcount
     * @return
     */
    @GetMapping("/nocheckcount")
    public List<WorkInfo> findNocheckCount(){return service.findNocheckCount();
    }
}
