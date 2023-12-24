package com.example.beathub.controller;
import com.example.beathub.entity.WorkInfo;
import com.example.beathub.service.WorkService;
import com.example.beathub.util.FileUtil;
import com.example.beathub.vo.voUserWorkLike;
import com.example.beathub.vo.*;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.beathub.vo.voWorkUser;
import com.example.beathub.vo.voVideoFire;
import com.example.beathub.vo.voScoreFire;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.UUID;

@RestController
@RequestMapping("work")
@CrossOrigin
public class WorkController {
    @Autowired
    private WorkService service;

    /**
     * 专栏分页
     * @param pageNum
     * @param pageSize
     * @param state
     * @param workname
     * @return
     */
    @GetMapping("/textpages")
    public PageInfo<voWorkUser> getTextPages(Integer pageNum, Integer pageSize,String workname,String state){
        PageInfo<voWorkUser> pageInfo = service.findTextPages(pageNum,pageSize,workname,state);
        return pageInfo;
    }

    /**
     * 视频分页
     * @param pageNum
     * @param pageSize
     * @param state
     * @param workname
     * @return
     */
    @GetMapping("/videopages")
    public PageInfo<voWorkUser> getVideoPages(Integer pageNum, Integer pageSize,String workname,String state){
        PageInfo<voWorkUser> pageInfo = service.findVideoPages(pageNum,pageSize,workname, state);
        return pageInfo;
    }

    /**
     * 乐曲分页
     * @param pageNum
     * @param pageSize
     * @param state
     * @param workname
     * @return
     */
    @GetMapping("/musicpages")
    public PageInfo<voWorkUser> getMusicPages(Integer pageNum, Integer pageSize,String workname,String state){
        PageInfo<voWorkUser> pageInfo = service.findMusicPages(pageNum,pageSize, workname,state);
        return pageInfo;
    }


    /**
     * 乐谱分页
     * @param pageNum
     * @param pageSize
     * @param state
     * @param workname
     * @return
     */
    @GetMapping("/scorepages")
    public PageInfo<voWorkUser> getScorePages(Integer pageNum, Integer pageSize,String workname,String state){
        PageInfo<voWorkUser> pageInfo = service.findScorePages(pageNum,pageSize, workname,state);
        return pageInfo;
    }

    /**
     *返回所有专栏作品信息 http://localhost:8080/work/list1?workname=s&state=a
     * @return
     */
    @GetMapping("/list1")
    public List<voWorkUser> getAllWork1(String workname,String state){
        List<voWorkUser> infoList1 = new ArrayList<>();
        infoList1 = service.findWorkBYworksort1(workname,state);
        return infoList1;
    }



    @GetMapping("/list2")
    public List<voWorkUser> getAllWork2(String workname,String state){
        List<voWorkUser> infoList2 = new ArrayList<>();
        infoList2 = service.findWorkBYworksort2(workname,state);
        return infoList2;
    }
    @GetMapping("/list3")
    public List<voWorkUser> getAllWork3(String workname,String state){
        List<voWorkUser> infoList3 = new ArrayList<>();
        infoList3 = service.findWorkBYworksort3(workname,state);
        return infoList3;
    }
    @GetMapping("/list4")
    public List<voWorkUser> getAllWork4(String workname,String state){
        List<voWorkUser> infoList4 = new ArrayList<>();
        infoList4 = service.findWorkBYworksort4(workname,state);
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

    /**日期计数信息：http://localhost:8080/work/datecount post请求
     */
    @GetMapping("/datecount")
    public List<WorkInfo> findDateCount(){return service.findDateCount();
    }
    /**类别计数信息：http://localhost:8080/work/sortcount  post请求
     */
    @GetMapping("/sortcount")
    public List<WorkInfo> findSortCount(){return service.findSortCount();
    }
    /**视频计数信息：http://localhost:8080/work/vediocount  post请求
     */
    @GetMapping("/vediocount")
    public List<WorkInfo> findVedioCount(){return service.findVedioCount();
    }
    /**专栏计数信息：http://localhost:8080/work/textcount  post请求
     */
    @GetMapping("/textcount")
    public List<WorkInfo> findTextCount(){return service.findTextCount();
    }
    /**乐曲计数信息：http://localhost:8080/work/musiccount  post请求
     */
    @GetMapping("/musiccount")
    public List<WorkInfo> findMusicCount(){return service.findMusicCount();
    }
    /**类别计数信息：http://localhost:8080/work/scorecount  post请求
     */
    @GetMapping("/scorecount")
    public List<WorkInfo> findScoreCount(){return service.findScoreCount();
    }

    /**前端取得视频数据：http://localhost:8080/work/videofire
     *
     * @return
     */
    @GetMapping("/videofire")
    public List<voVideoFire> findVideoFire(){return service.findVideoFire();
    }

    /**
     * 前端获取推荐视频数据：http://localhost:8080/work/videolimit
     * @return
     */
    @GetMapping("/videolimit")
    public List<voVideoFire> findVideolimit(){return service.findVideolimit();
    }

    @GetMapping("/Scorefire")
    public List<voScoreFire> findScoreFire(String workname){
        return service.findScoreFire(workname);
    }

    /**
     * 前端搜索相关视频数据：http://localhost:8080/work/videoonly/${workname}
     * @param workname
     * @return
     */
    @GetMapping("/videoonly/{workname}")
    public List<voVideoFire> findVideoonly(@PathVariable String workname){
        return service.findVideoonly(workname);
    }

    /**
     * 用户投稿作品：http://localhost:8080/work/add
     * @param worktag
     * @return
     */
    @PostMapping("add")
    public Integer addWork(voWorkUser worktag) {
        return service.insertWork(worktag);
    }

    /**
     * 前端视频详情页推荐功能：http://localhost:8080/work/same/${tagid}
     * @param tagid
     * @return
     */
    @GetMapping("same/{tagid}")
    public List<voVideoFire> findsameVideo(@PathVariable Integer tagid){
        return service.findsameVideo(tagid);
    }

    /**
     * 进入相关视频页面自动+1:http://localhost:8080/work/share/{workid}
     * @param workid
     * @return
     */
    @GetMapping("share/{workid}")
    public Integer sharecount(@PathVariable Integer workid){
        return service.sharecount(workid);
    }

    /**
     * 获取的统计播放量显示：http://localhost:8080/work/shareshow/{workid}
     * @param workid
     * @return
     */
    @GetMapping("shareshow/{workid}")
    public List<voVideoFire> shareshow(@PathVariable Integer workid){
        return service.shareshow(workid);
    }

    /**
     * 前端乐谱查询页面功能：http://localhost:8080/work/Scoreonly/{workname}
     * @param workname
     * @return
     */
    @GetMapping("/Scoreonly/{workname}")
    public List<voScoreFire> findScoreonly(@PathVariable String workname){
        return service.findScoreonly(workname);
    }

    /**
     * 前端搜索相关专栏内容：http://localhost:8080/work/textonly/{workname}
     * @param workname
     * @return
     */
    @GetMapping("textonly/{workname}")
    public List<voTextFire> findtextonly(@PathVariable String workname){
        return service.findtextonly(workname);
    }

    /**
     * 前端获取专栏数据：http://localhost:8080/work/textfire
     * @return
     */
    @GetMapping("/textfire")
    public List<voTextFire> findtextfire(){
        return service.findtextFire();
    }

    /**
     * 前端获取专栏数据：http://localhost:8080/work/textcomment
     * @return
     */
    @GetMapping("/textcomment")
    public List<voTextFire> findtextcomment(){
        return service.findtextcomment();
    }

    /**
     * 前端获取专栏数据：http://localhost:8080/work/texttime
     * @return
     */
    @GetMapping("/texttime")
    public List<voTextFire> findtexttime(){
        return service.findtexttime();
    }

    /**
     * 前端获取专栏数据：http://localhost:8080/work/texthot
     * @return
     */
    @GetMapping("/texthot")
    public List<voTextFire> findtexthot(){
        return service.findtextfire();
    }




    @PostMapping("addPic")
    @ResponseBody
    public String addPic(MultipartFile file) throws IOException{
    //获取文件后缀名
        String preName = file.getOriginalFilename().
        substring(file.getOriginalFilename().
       lastIndexOf("."));
   //生成一个随机名称
        String name = UUID.randomUUID().toString();
        //组合成图片名
        String newFileName = name+preName;
        //图片写入磁盘
        String filePath = FileUtil.getUpLoadFilePath();
        //file.transferTo(new File(filePath,newFileName));
        try {
        FileUtil.uploadFile(file.getBytes(),filePath,newFileName);}
        catch (Exception e) {
        //TODO: handle exception

        }
        return "picture/"+newFileName;
    }

    @PostMapping("upload")
    public String upload(MultipartFile file) {
        String oldFileName = file.getOriginalFilename();
        if (oldFileName == null) {
            return "";
        }
        String typeName = oldFileName.substring(oldFileName.lastIndexOf('.'));

            String filePath = FileUtil.getUpLoadFilePath();

            String newFileName = System.currentTimeMillis() + "_" + oldFileName;
            try {
                FileUtil.uploadFile(file.getBytes(), filePath, newFileName);
                System.out.println(filePath + "/" + newFileName);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            return "http://localhost:8080/upload/"+newFileName;
        }


    @PostMapping("uploadmore")
    public List<String> uploadmore(MultipartFile[] files) {
        List<String> list = new ArrayList<>();
        for (MultipartFile file : files) {
            String oldFileName = file.getOriginalFilename();
            if (oldFileName == null) {
                return list;
            }
            String typeName = oldFileName.substring(oldFileName.lastIndexOf('.'));
            if (!typeName.equals(".png") && !typeName.equals(".jpg")) {
                return list;
            }
            String filePath = FileUtil.getUpLoadFilePath();
            String newFileName = System.currentTimeMillis() + "_" + oldFileName;
            try {
                FileUtil.uploadFile(file.getBytes(), filePath, newFileName);
                System.out.println(filePath + "/" + newFileName);
                list.add(newFileName);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        return list;
    }

    /**
     * 个人用户查看投稿作品信息：http://localhost:8080/work/workstate/{uname}
     * @param uname
     * @return
     */
    @GetMapping("/workstate/{uname}")
    public List<voWorkUser> findWorkState(@PathVariable String uname){
        return service.findWorkState(uname);
    }

    /**
     * 个人投稿作品申诉：http://localhost:8080/work/shensu
     * @param workid
     * @return
     */
    @PostMapping("shensu")
    public Integer shensuwork(voWorkUser workid){
        return service.shensuwork(workid);
    }

    /**
     * 重新投稿获取信息反显：http://localhost:8080/work/first/{workid}
     * @param workid
     * @return
     */
    @GetMapping("first/{workid}")
    public List<voWorkUser> findAllworkfirst(@PathVariable Integer workid){
        return service.findAllworkfirst(workid);
    }

    /**
     * 前端用户重新投稿视频：http://localhost:8080/work/reload
     * @param work
     * @return
     */
    @PostMapping("reload")
    public Integer reloadwork(voWorkUser work){
        return service.reloadwork(work);
    }
}












