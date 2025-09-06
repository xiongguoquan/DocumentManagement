package com.example.documentmanagement.service;

import com.example.documentmanagement.po.RecycleFile;

import java.util.List;

public interface RecycleFileService {
    List<RecycleFile> findAllRecycleFiles();
    int addRecycleFile(RecycleFile recycleFile);
    int deleteRecycleFile(int recycleId);
    int deleteRecycleFileByLoginName(String loginName);
    RecycleFile findRecycleFileById(int recycleId);
}