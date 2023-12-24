package com.example.beathub.controller;
import com.example.beathub.entity.UserInfo;
import com.example.beathub.service.UserService;
import com.example.beathub.vo.voUserWorkLike;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("user")
@CrossOrigin
public class UserController {
    @Autowired
    private UserService service;

    @GetMapping("/pages")
    public PageInfo<UserInfo> getPagesUser(Integer pageNum, Integer pageSize, String uname){
        PageInfo<UserInfo> pageInfo = service.findUserPages(pageNum,pageSize,uname);
        return pageInfo;
    }
    @GetMapping("list")
    public List<UserInfo> findAllUser(String uname){
        return service.findAllUser(uname);
    }
    /**
     * 修改学生信息： http://localhost:8080/user/update post请求
     * @param userInfo
     * @return
     */
    @PostMapping("update")
    public Integer updateUser(@RequestBody UserInfo userInfo){
        return service.updateUser(userInfo);
    }

    /**
     * 根据主键编号提取用户信息： http://localhost:8080/get/#{id}    get请求
     * @return
     */
    @GetMapping("/get/{id}")
    public UserInfo getUserBYID(@PathVariable("id") Integer uid){
        UserInfo info =service.findUserBYID(uid);
        return info;
    }

    /**
     * 根据主键编号删除用户信息：http://localhost:8080/del/#{id}
     * @param uid
     * @return
     */
    @GetMapping("/del/{id}")
    public Integer deleteUserBYID(@PathVariable("id") Integer uid){
        return service.deleteBYID(uid);
    }

    /**
     * 添加学生信息：  http://localhost:8080/user/odd post请求
     * @param userInfo
     * @return
     */


    @PostMapping("add")
    public Integer addUser(UserInfo userInfo){
        return service.insertUser(userInfo);
    }

    /**
     * 根据主键编号提取用户信息： http://localhost:8080/get1/#{uname}    get请求
     * @return
     */
    @GetMapping("/query/{uname}")
    public UserInfo getUserBYNAME(@PathVariable("uname") String uname){
        return service.findUserBYNAME(uname);
    }


    @PostMapping("change")
    public Integer updateUserself(UserInfo userInfo){

        return service.updateUser(userInfo);
    }
}
