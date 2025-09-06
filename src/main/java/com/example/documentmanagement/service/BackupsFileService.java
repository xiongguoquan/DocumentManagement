package com.example.documentmanagement.service;

import com.example.documentmanagement.po.File;

public interface BackupsFileService {
    File findFileFromBackupsByFileId(int fileId);
    int addFileToBackups(File file);
    int deleteFileFromBackups(int fileId);
    File findFileFromBackupsByFileName(String fileName);
}
