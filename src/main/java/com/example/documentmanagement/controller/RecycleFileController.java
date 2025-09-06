package com.example.documentmanagement.controller;

import com.example.documentmanagement.po.File;
import com.example.documentmanagement.po.RecycleFile;
import com.example.documentmanagement.service.BackupsFileService;
import com.example.documentmanagement.service.DownLoadFileStoreService;
import com.example.documentmanagement.service.FileService;
import com.example.documentmanagement.service.RecycleFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/recycle")
public class RecycleFileController {
    @Autowired
    RecycleFileService recycleFileService;
    @Autowired
    FileService fileService;
    @Autowired
    DownLoadFileStoreService downLoadFileStoreService;
    @Autowired
    BackupsFileService backupsFileService;
    @RequestMapping("/to_recover_file")
    @ResponseBody
    public String recoverFile(int recycleId){
        RecycleFile recycleFile=recycleFileService.findRecycleFileById(recycleId);
        recycleFileService.deleteRecycleFile(recycleId);
        backupsFileService.deleteFileFromBackups(recycleFile.getFile().getFileId());
        File file=recycleFile.getFile();
        int res=fileService.addFileFromStore(file);
        if (res==1)
            return "SUCCESS";
        return "FAIL";
    }
    @RequestMapping("/to_delete_file")
    @ResponseBody
    public String deleteRecycleFile(int recycleId){
        RecycleFile recycleFile=recycleFileService.findRecycleFileById(recycleId);
        int res=recycleFileService.deleteRecycleFile(recycleId);
        int res1=backupsFileService.deleteFileFromBackups(recycleFile.getFile().getFileId());
        if (res==res1)
            return "SUCCESS";
        return "FAIL";
    }


    }