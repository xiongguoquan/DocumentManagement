package com.example.documentmanagement.mapper;

import com.example.documentmanagement.po.RecentFile;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface RecentFileMapper {
    int addRecentFile(RecentFile recentFile); // 添加此方法
    int deleteRecentFile(int fileId);
    List<RecentFile> findAllRecentFiles();
    int deleteRecentFileByLoginName(String loginName);
}