package com.example.documentmanagement.mapper;

import com.example.documentmanagement.po.DownloadFile;
import com.example.documentmanagement.po.UserId_FileId;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface DownloadFileMapper {
    List<DownloadFile> findDownloadFilesByUserId(int userId);
    int addDownloadFile(DownloadFile downloadFile);
    int deleteFileByDownLoadId(int downLoadId);
    DownloadFile findDownloadFilesByUserIdAndFileId(UserId_FileId uf);
    DownloadFile findFilesByDownLoadId(int downLoadId);
    List<DownloadFile> findDownLoadFilesByFileId(int fileId);
}