package com.example.documentmanagement.mapper;

import com.example.documentmanagement.po.File;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface DownLoadFileStoreMapper {
    int addDownLoadFileToStore(File file);
    int deleteFileFromStore(int fileId);
    File findFileFromStoreByFileId(int fileId);
}
