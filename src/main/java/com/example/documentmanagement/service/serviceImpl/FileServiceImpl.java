package com.example.documentmanagement.service.serviceImpl;

import com.example.documentmanagement.mapper.BackupsFileMapper;
import com.example.documentmanagement.mapper.FileMapper;
import com.example.documentmanagement.mapper.RecycleFileMapper;
import com.example.documentmanagement.po.File;
import com.example.documentmanagement.po.RecycleFile;
import com.example.documentmanagement.po.User;
import com.example.documentmanagement.service.FileService;
import com.example.documentmanagement.service.RecentFileService;
import com.example.documentmanagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
@Transactional
public class FileServiceImpl implements FileService {
    private String loginName;//登录名
    @Autowired
    private FileMapper fileMapper;
    @Autowired
    private RecycleFileMapper recycleFileMapper;
    @Autowired
    BackupsFileMapper backupsFileMapper;
    @Autowired
    UserService userService;
    @Autowired
    RecentFileService recentFileService;
    @Override
    public List<File> findAllFiles() {
        return fileMapper.findAllFiles();
    }

    @Override
    public File findFileByFileId(int fileId) {
        return fileMapper.findFileByFileId(fileId);
    }

    @Override
    public int addFile(File file) {

        return fileMapper.addFile(file);
    }

    @Override
    public int updateFile(File file) {
        Date now = new Date(); // 获取当前时间
        file.setCorrTime(now);
        return fileMapper.updateFile(file);
    }
    public void init(String loginName){
        this.loginName=loginName;
    }

    @Override
    public int addFileFromStore(File file) {
        return fileMapper.addFileFromStore(file);
    }

    @Override
    public int deleteFile(int fileId) {
        File file=fileMapper.findFileByFileId(fileId);
        backupsFileMapper.addFileToBackups(file);
        RecycleFile recycleFile=new RecycleFile();
        fileMapper.deleteFile(fileId);
        File file1=backupsFileMapper.findFileFromBackupsByFileId(fileId);
        System.out.println("delete里的loginName："+loginName);
        User user= userService.findUserByLoginName(loginName);
        recycleFile.setLoginName(user.getUserName());
        recycleFile.setFile(file1);
        recycleFile.setRecycleTime(new Date());
        System.out.println(recycleFile);
        recentFileService.deleteRecentFile(fileId);
        return recycleFileMapper.addRecycleFile(recycleFile);
    }

    public File findFileByFileName(String fileName){
        return fileMapper.findFileByFileName(fileName);
    }
}