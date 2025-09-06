package com.example.documentmanagement.service;

import com.example.documentmanagement.po.File;

import java.util.List;

public interface FileService {
    List<File> findAllFiles();
    File findFileByFileId(int fileId);
    int addFile(File file);
    int updateFile(File file);
    int deleteFile(int fileId);
    File findFileByFileName(String fileName);
    void init(String loginName);
    int addFileFromStore(File file);
}