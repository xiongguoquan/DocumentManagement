package com.example.documentmanagement.service.serviceImpl;

import com.example.documentmanagement.mapper.DownLoadFileStoreMapper;
import com.example.documentmanagement.po.File;
import com.example.documentmanagement.service.DownLoadFileStoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class DownLoadFileStoreServiceImpl implements DownLoadFileStoreService {

    @Autowired
    DownLoadFileStoreMapper downLoadFileStoreMapper;

    @Override
    public int addDownLoadFileToStore(File file) {
        return downLoadFileStoreMapper.addDownLoadFileToStore(file);
    }

    @Override
    public int deleteFileFromStore(int fileId) {
        return downLoadFileStoreMapper.deleteFileFromStore(fileId);
    }

    @Override
    public File findFileFromStoreByFileId(int fileId) {
        return downLoadFileStoreMapper.findFileFromStoreByFileId(fileId);
    }
}
