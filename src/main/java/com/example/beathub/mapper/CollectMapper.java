package com.example.beathub.mapper;

import com.example.beathub.entity.CollectInfo;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper

public interface CollectMapper<voUserWorkCollect> {
    @Select("select W.workid,C.collectid,W.workname,W.worksort,U.uid\n"+
            "from collectinfo C \n"+
            "join workinfo W on C.workid=W.workid\n" +
            "join userinfo U on C.uid = U.uid\n")
    List<voUserWorkCollect>findAllCollect();

    @Select("select W.workid,C.collectid,W.workname,W.worksort,U.uid\n"+
            "from collectinfo C \n"+
            "join workinfo W on C.workid=W.workid\n" +
            "join userinfo U on C.uid = U.uid\n"+
            "where W.workname LIKE '%{workname}'\n"+
            "ORDER BY collectid")
    List<CollectInfo> findCollectByName(String workname);

    @Delete(("DELETE FROM collectinfo WHERE  workid= #{workid}"))
    Integer deleteByName(String workname);
}
