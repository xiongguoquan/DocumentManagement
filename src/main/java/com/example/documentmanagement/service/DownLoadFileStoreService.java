package com.example.documentmanagement.service;

import com.example.documentmanagement.po.File;

public interface DownLoadFileStoreService {
    int addDownLoadFileToStore(File file);
    int deleteFileFromStore(int fileId);
    File findFileFromStoreByFileId(int fileId);
}
