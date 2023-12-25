package com.example.beathub.entity;
import java.util.Date;
import lombok.Data;
import org.apache.ibatis.type.NStringTypeHandler;

@Data
public class WorkInfo {
    private Integer tagid;
    private Integer workid;
    private String workname;
    private String introduction;
    private String worksort;
    private String state;
    private String work;
    private String cover;
    private String create_date;
    private Integer uid;
    private Integer workcount;//时间戳和作品数
    private Integer worksortcount;//作品分类和数量
    private Integer sortcount;
    private Integer vediocount;
    private Integer musiccount;
    private Integer scorecount;
    private Integer textcount;
    private Integer statecount1;
    private Integer statecount2;
    private Integer statecount3;
    private Integer statecount4;
    private Integer sharecount;
    private String beizhu;
    private String feedback;
}
