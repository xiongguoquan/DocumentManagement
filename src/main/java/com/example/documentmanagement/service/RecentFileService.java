package com.example.documentmanagement.service;

import com.example.documentmanagement.po.RecentFile;

import java.util.List;

public interface RecentFileService {
    int addRecentFile(RecentFile recentFile); // 添加此方法
    int deleteRecentFile(int fileId);
    List<RecentFile> findAllRecentFiles();
    int deleteRecentFileByLoginName(String loginName);
}