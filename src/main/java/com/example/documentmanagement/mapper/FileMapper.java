package com.example.documentmanagement.mapper;

import com.example.documentmanagement.po.File;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface FileMapper {
    List<File> findAllFiles();
    File findFileByFileId(int fileId);
    int addFile(File file);
    int updateFile(File file);
    int deleteFile(int fileId);
    File findFileByFileName(String fileName);
    int addFileFromStore(File file);
}