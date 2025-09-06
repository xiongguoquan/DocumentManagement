package com.example.documentmanagement.service;

import com.example.documentmanagement.po.DownloadFile;
import com.example.documentmanagement.po.UserId_FileId;

import java.util.List;

public interface DownloadFileService {
    List<DownloadFile> findDownloadFilesByUserId(int userId);
    int addDownloadFile(DownloadFile downloadFile);
    int deleteFileByDownLoadId(int downLoadId);
    DownloadFile findDownloadFilesByUserIdAndFileId(UserId_FileId uf);
    DownloadFile findFilesByDownLoadId(int downLoadId);
    List<DownloadFile> findDownLoadFilesByFileId(int fileId);
    void initUserId(int userId);
}