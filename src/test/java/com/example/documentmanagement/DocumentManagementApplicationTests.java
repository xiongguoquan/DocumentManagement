package com.example.documentmanagement;

import com.example.documentmanagement.service.DownLoadFileStoreService;
import com.example.documentmanagement.service.DownloadFileService;
import com.example.documentmanagement.service.FileService;
import com.example.documentmanagement.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DocumentManagementApplicationTests {
    @Autowired
    DownLoadFileStoreService downLoadFileStoreService;
    @Autowired
    DownloadFileService downloadFileService;
    @Autowired
    FileService fileService;
    @Autowired
    UserService userService;
    @Test
    void test1() {
/*
        File file = fileService.findFileByFileId(1);
        downLoadFileStoreService.addDownLoadFileToStore(file);*/
 /*       User user=userService.findUserByUserId(3);
        File file=fileService.findFileByFileId(4);
        DownloadFile downloadFile=new DownloadFile();
        downloadFile.setFile(file);
        downloadFile.setUser(user);
        downloadFile.setDownLoadTime(new Date());
        int res=downloadFileService.addDownloadFile(downloadFile);
        System.out.println(res);*/
        int res1=downloadFileService.deleteFileByDownLoadId(8);

    }

}
