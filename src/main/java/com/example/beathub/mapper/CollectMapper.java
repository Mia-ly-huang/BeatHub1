package com.example.beathub.mapper;

import com.example.beathub.entity.CollectInfo;
import com.example.beathub.vo.voUserWorkCollect;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper

public interface CollectMapper{
    @Select("select W.workid,C.collectid,W.workname,W.worksort\n"+
            "from collectinfo C \n"+
            "join workinfo W on C.workid=W.workid\n" +
            "join userinfo U on C.uid = U.uid\n")
    List<voUserWorkCollect>findAllCollect();

   @Select("select W.workid,C.collectid,W.workname,W.worksort,U.uid,C.create_date,U.phone,U.uname\n"+
            "from collectinfo C \n"+
            "join workinfo W on C.workid=W.workid\n" +
            "join userinfo U on C.uid = U.uid\n"+
            "where W.workname LIKE '%${workname}%'\n"+
            "ORDER BY collectid")
   List<voUserWorkCollect> findCollectByName(String workname);

    @Delete(("DELETE FROM collectinfo WHERE  workid= #{workid}"))
    Integer deleteByName(String workname);

    @Select("select W.workid,C.collectid,W.workname,W.worksort,C.create_date,U.uid,U.phone,U.uname\n"+
            "from collectinfo C \n"+
            "join workinfo W on C.workid=W.workid\n" +
            "join userinfo U on C.uid = U.uid\n"+
            "where C.collectid= #{collectid} \n")
    List<voUserWorkCollect> findCollectById(Integer collectid);
}
