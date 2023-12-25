package com.example.beathub.controller;

import com.example.beathub.entity.WorkInfo;
import com.example.beathub.service.CheckService;
import com.example.beathub.vo.voWorkUser;
import com.github.pagehelper.PageInfo;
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
    public List<voWorkUser> findAllVideo(String workname){

        return service.findAllVideo(workname);
    }
    @GetMapping("/score")
    public List<voWorkUser> findAllScore(String workname){

        return service.findAllScore(workname);
    }
    @GetMapping("/music")
    public List<voWorkUser> findAllMusic(String workname){
        return service.findAllMusic(workname);
    }
    @GetMapping("/text")
    public List<voWorkUser> findAllText(String workname){

        return service.findAllText(workname);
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
    @GetMapping("/pages")
    public PageInfo<voWorkUser> findPageVideo(Integer pageNum,Integer pageSize, String workname){
        PageInfo<voWorkUser> pageInfov = service.findPageVideo(pageNum,pageSize,workname);
        return pageInfov;
    }
    @GetMapping("/pages2")
    public PageInfo<voWorkUser> findPageScore(Integer pageNum,Integer pageSize, String workname){
        PageInfo<voWorkUser> pageInfos = service.findPageScore(pageNum,pageSize,workname);
        return pageInfos;
    }
    @GetMapping("/pages3")
    public PageInfo<voWorkUser> findPageMusic(Integer pageNum,Integer pageSize, String workname){
        PageInfo<voWorkUser> pageInfom = service.findPageMusic(pageNum,pageSize,workname);
        return pageInfom;
    }
    @GetMapping("/pages4")
    public PageInfo<voWorkUser> findPageText(Integer pageNum,Integer pageSize, String workname){
        PageInfo<voWorkUser> pageInfot = service.findPageText(pageNum,pageSize,workname);
        return pageInfot;
    }
    @GetMapping("/feedbackvideo")
    public List<voWorkUser> feedbackAllVideo(String workname){

        return service.feedbackAllVideo(workname);
    }
    @GetMapping("/feedbackscore")
    public List<voWorkUser> feedbackAllScore(String workname){

        return service.feedbackAllScore(workname);
    }
    @GetMapping("/feedbackmusic")
    public List<voWorkUser> feedbackAllMusic(String workname){
        return service.feedbackAllMusic(workname);
    }
    @GetMapping("/feedbacktext")
    public List<voWorkUser> feedbackAllText(String workname){

        return service.feedbackAllText(workname);
    }

}
