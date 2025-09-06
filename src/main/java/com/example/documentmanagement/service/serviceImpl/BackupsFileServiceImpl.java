package com.example.documentmanagement.service.serviceImpl;

import com.example.documentmanagement.mapper.BackupsFileMapper;
import com.example.documentmanagement.po.File;
import com.example.documentmanagement.service.BackupsFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class BackupsFileServiceImpl implements BackupsFileService {
    @Autowired
    BackupsFileMapper backupsFileMapper;
    @Override
    public File findFileFromBackupsByFileId(int fileId) {
        return backupsFileMapper.findFileFromBackupsByFileId(fileId);
    }

    @Override
    public int addFileToBackups(File file) {
        return backupsFileMapper.addFileToBackups(file);
    }

    @Override
    public int deleteFileFromBackups(int fileId) {
        return backupsFileMapper.deleteFileFromBackups(fileId);
    }

    @Override
    public File findFileFromBackupsByFileName(String fileName) {
        return backupsFileMapper.findFileFromBackupsByFileName(fileName);
    }
}
