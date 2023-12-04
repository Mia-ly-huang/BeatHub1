package com.example.beathub.controller;
import com.example.beathub.entity.WorkInfo;
import com.example.beathub.service.WorkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.beathub.vo.voWorkUser;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("work")
@CrossOrigin
public class WorkController {
    @Autowired
    private WorkService service;
    /**
     *返回所有专栏作品信息 http://localhost:8080/work/list1/{workname}
     */
    @GetMapping("/list1")
    public List<voWorkUser> getAllWork1(String worksort ,String workname,String state,String uname){
        List<voWorkUser> infoList1 = new ArrayList<>();
        infoList1 = service.findWorkBYworksort1(worksort,workname,state,uname);
        return infoList1;
    }
    @GetMapping("/list2")
    public List<voWorkUser> getAllWork2(String worksort,String workname){
        List<voWorkUser> infoList2 = new ArrayList<>();
        infoList2 = service.findWorkBYworksort2(worksort,workname);
        return infoList2;
    }
    @GetMapping("/list3")
    public List<voWorkUser> getAllWork3(String worksort,String workname){
        List<voWorkUser> infoList3 = new ArrayList<>();
        infoList3 = service.findWorkBYworksort3(worksort,workname);
        return infoList3;
    }
    @GetMapping("/list4")
    public List<voWorkUser> getAllWork4(String worksort,String workname){
        List<voWorkUser> infoList4 = new ArrayList<>();
        infoList4 = service.findWorkBYworksort4(worksort,workname);
        return infoList4;
    }



    /**根据主键编号查询作品信息：http://localhost:8080/work/get/#{workid}
     * @param workid
     * @return
     */
    @GetMapping("/get/{workid}")
    public voWorkUser getWork(@PathVariable("workid") Integer workid){
        //return service.findAllWorkAndUser(workid);
        return service.findAllWorkAndUser(workid).get(0);
    }
    /**根据主键编号删除作品信息：http://localhost:8080/work/del/#{workid}，编号随意，只要数据库中存在
     * @param workid
     * @return
     */
    @GetMapping("/del/{id}")
    public Integer deleteBYID(@PathVariable("id") Integer workid){
        return service.deleteBYID(workid);
    }

    /**更新作品信息：http://localhost:8080/work/update/  post请求
     * @param work
     * @return
     */
    @PostMapping ("update")
    public Integer updateWork(@RequestBody WorkInfo work){
        return service.updateWork(work);
    }
}




