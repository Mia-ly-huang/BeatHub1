package com.example.beathub.entity;
import java.util.Date;
import lombok.Data;
import org.apache.ibatis.type.NStringTypeHandler;

@Data
public class WorkInfo {
    private Integer workid;
    private String workname;
    private String introduction;
    private String worksort;
    private String state;
    private String work;
    private String cover;
    private Date create_date;
    private Integer uid;

}
