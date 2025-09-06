package com.example.documentmanagement.mapper;

import com.example.documentmanagement.po.File;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface BackupsFileMapper {
    File findFileFromBackupsByFileId(int fileId);
    int addFileToBackups(File file);
    int deleteFileFromBackups(int fileId);
    File findFileFromBackupsByFileName(String fileName);
}
