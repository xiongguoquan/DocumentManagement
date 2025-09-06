package com.example.documentmanagement.controller;

import com.example.documentmanagement.po.DownloadFile;
import com.example.documentmanagement.po.File;
import com.example.documentmanagement.po.User;
import com.example.documentmanagement.service.DownLoadFileStoreService;
import com.example.documentmanagement.service.DownloadFileService;
import com.example.documentmanagement.service.FileService;
import com.example.documentmanagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpSession;
import java.util.Date;

@Controller
@RequestMapping("/download")
public class DownloadFileController {
    int userId;
    @Autowired
    DownLoadFileStoreService downLoadFileStoreService;
    @Autowired
    DownloadFileService downloadFileService;
    @Autowired
    UserService userService;
    @Autowired
    FileService fileService;
    @RequestMapping("/to_downLoad_file")
    @ResponseBody
    public String downLoadFile (int fileId, HttpSession session){
        User user=userService.findUserByLoginName((String)session.getAttribute("loginName"));
        this.userId=user.getUserId();
        downloadFileService.initUserId(userId);
        DownloadFile downloadFile=new DownloadFile();
        downloadFile.setUser(user);
        downloadFile.setFile(fileService.findFileByFileId(fileId));
        downloadFile.setDownLoadTime(new Date());
        int res= downloadFileService.addDownloadFile(downloadFile);
        return res > 0 ? "SUCCESS" : "FAIL";
    }

    @RequestMapping("/to_delete_file")
    @ResponseBody
    public String delete_downLoadFile(int downLoadId){
        int res=downloadFileService.deleteFileByDownLoadId(downLoadId);
        return res > 0 ? "SUCCESS" : "FAIL";
    }

    @RequestMapping("/to_look_file")
    @ResponseBody
    public File look_file(int fileId){
        File file=fileService.findFileByFileId(fileId);
        return file;
    }

}