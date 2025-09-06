package com.example.documentmanagement.controller;

import com.example.documentmanagement.po.File;
import com.example.documentmanagement.po.RecentFile;
import com.example.documentmanagement.service.FileService;
import com.example.documentmanagement.service.RecentFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/recent")
public class RecentFileController {
    @Autowired
    RecentFileService recentFileService;
    @Autowired
    FileService fileService;
    @RequestMapping("/add_recentFile")
    public String addRecentFile(File file){
        File file1=fileService.findFileByFileName(file.getFileName());
        RecentFile recentFile=new RecentFile(file1.getUserName(),file1);
        int res = recentFileService.addRecentFile(recentFile);
        System.out.println("需要添加的文档："+recentFile);
        System.out.println("是否添加成功："+(res==1));
        return "forward:/to_home_page?page=1&homePage=2";
    }

    @RequestMapping("/find_AllRecentFile")
    public String findAllRecentFile(){

        return "forward:/to_home_page?page=1&homePage=3";
    }

}