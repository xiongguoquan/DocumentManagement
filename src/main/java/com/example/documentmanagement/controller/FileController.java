package com.example.documentmanagement.controller;

import com.example.documentmanagement.po.File;
import com.example.documentmanagement.service.FileService;
import com.example.documentmanagement.service.RecentFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpSession;
import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/file")
public class FileController {
    @Autowired
    FileService fileService;
    @Autowired
    RecentFileService recentFileService;

    @RequestMapping("/delete_file")
    @ResponseBody
    public String deleteFile(int fileId,HttpSession session){
     /*   File file=fileService.findFileByFileId(fileId);
        RecentFile recentFile=recentFileService.*/
        String loginName=(String)session.getAttribute("loginName");
        fileService.init(loginName);
        int res = fileService.deleteFile(fileId);
        System.out.println("需要删除的文档的Id："+fileId);
        System.out.println("是否删除成功："+(res==1));
        return res > 0 ? "SUCCESS" : "FAIL";
    }
    

    @RequestMapping("/to_edit_file")
    @ResponseBody
    public File toEditFile(int fileId){
        System.out.println("需要编辑的文档Id："+fileId);
        File file=fileService.findFileByFileId(fileId);
        System.out.println("需要编辑的文档："+file.toString());
        return file;
    }
    @PostMapping("/batch_delete")
    public ResponseEntity<String> batchDelete(@RequestBody List<Integer> fileIds,HttpSession session) {
        String loginName=(String)session.getAttribute("loginName");
        fileService.init(loginName);
        if (fileIds == null || fileIds.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No file IDs provided");
        }

        int res = 0;
        for (Integer fileId : fileIds) {
            res += fileService.deleteFile(fileId);
        }
        if (res == fileIds.size()) {
            return ResponseEntity.ok("SUCCESS");
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("FAIL");
        }
    }
    @RequestMapping("/save_file")
    public String saveFile(File file){
        System.out.println("需要保存的文档："+file.toString());
        if (file.getFileId() > 0){  // 编辑
            File file1=fileService.findFileByFileId(file.getFileId());
            file.setCreateTime(file1.getCreateTime());
            file.setCorrTime(new Date());
            fileService.updateFile(file);
        }
        else{   // 添加
            Date now=new Date();
            file.setCorrTime(now);
            file.setCreateTime(now);
           fileService.addFile(file);
        }
        return "forward:/recent/add_recentFile";
        /*return "forward:/to_home_page?page=1&homePage=2";*/
    }

}