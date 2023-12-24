package com.example.beathub.controller;
import com.example.beathub.entity.AdminInfo;
import com.example.beathub.entity.UserInfo;
import com.example.beathub.service.AdminService;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("admin")
@CrossOrigin
public class AdminController {
    @Autowired
    private AdminService service;
    @GetMapping("/pages")
    public PageInfo<AdminInfo> getPagesAdmin(Integer pageNum, Integer pageSize, String adminname){
        PageInfo<AdminInfo> pageInfo = service.findAdminPages(pageNum,pageSize,adminname);
        return pageInfo;
    }
    @GetMapping("list")
    public List<AdminInfo> findalladmin(String adminname){
        return service.findAllAdmin(adminname);
    }

    @PostMapping("update")
    public Integer updateAdmin(@RequestBody AdminInfo adminInfo){return service.updateAdmin(adminInfo);}

    /**
     * 根据主键编号提取管理员信息： http://localhost:8080/get/#{aid}    get请求
     * @return
     */
    @GetMapping("/get/{aid}")
    public AdminInfo getAdminBYID(@PathVariable("aid") Integer adminid){
        AdminInfo info =service.findAdminBYID(adminid);
        return info;
    }

    /**
     * 根据主键编号删除管理员信息：http://localhost:8080/del/#{aid}
     * @param adminid
     * @return
     */
    @GetMapping("/del/{aid}")
    public Integer deleteAdminBYID(@PathVariable("aid") Integer adminid){
        return service.deleteBYID(adminid);
    }
}
