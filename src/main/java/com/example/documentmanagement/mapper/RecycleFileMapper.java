package com.example.documentmanagement.mapper;

import com.example.documentmanagement.po.RecycleFile;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface RecycleFileMapper {
    List<RecycleFile> findAllRecycleFiles();
    int addRecycleFile(RecycleFile recycleFile);
    int deleteRecycleFile(int recycleId);
    int deleteRecycleFileByLoginName(String loginName);
    RecycleFile findRecycleFileById(int recycleId);

}