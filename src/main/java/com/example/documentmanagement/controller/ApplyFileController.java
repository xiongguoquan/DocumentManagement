package com.example.documentmanagement.controller;

import com.example.documentmanagement.po.*;
import com.example.documentmanagement.service.ApplyFileService;
import com.example.documentmanagement.service.FileService;
import com.example.documentmanagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpSession;
import java.util.Date;

@Controller
@RequestMapping("/apply")
public class ApplyFileController {
    @Autowired
    ApplyFileService applyFileService;

    @Autowired
    FileService fileService;

    @Autowired
    UserService userService;
    User user;
    @RequestMapping("/delete_file")
    @ResponseBody
    public String deleteFile(int applyId, HttpSession session){
        String loginName=(String)session.getAttribute("loginName");
        fileService.init(loginName);
        this.user= userService.findUserByLoginName(loginName);
        int res = applyFileService.deleteApplyFileByApplyId(applyId);
        return res > 0 ? "SUCCESS" : "FAIL";
    }


    @RequestMapping("/to_edit_file")
    @ResponseBody
    public ApplyFile toEditFile(int applyId, HttpSession session){
        String loginName=(String)session.getAttribute("loginName");
        this.user= userService.findUserByLoginName(loginName);
        ApplyFile applyFile=applyFileService.findFileByApplyId(applyId);
        return applyFile;
    }

    @RequestMapping("/save_file")
    public String saveFile(ApplyFile applyFile, HttpSession session){
        String loginName=(String)session.getAttribute("loginName");
        this.user= userService.findUserByLoginName(loginName);
        if (applyFile.getApplyId() > 0){  // 编辑
            ApplyFile applyFile1=applyFileService.findFileByApplyId(applyFile.getApplyId());
            applyFile.setApplyTime(applyFile1.getApplyTime());
            applyFile.setApplyUser(applyFile1.getApplyUser());
            AuditMess auditMess= applyFileService.findAuditMess(applyFile.getApplyId());
            int fileId=0;
            if (auditMess!=null){
                applyFileService.deleteAuditRecord(applyFile.getApplyId());
               fileId=applyFileService.findApplyId_FileId(applyFile.getApplyId());
                applyFileService.deleteApplyId_FileId(applyFile.getApplyId());

            }
            applyFile.setStats("未审批");
            applyFileService.updateApplyFile(applyFile);
            if (auditMess!=null&&fileId!=0)
                fileService.deleteFile(fileId);
        }
        else{   // 添加
            Date now=new Date();
            applyFile.setApplyTime(now);
            applyFile.setApplyUser(user.getUserName());
            applyFile.setStats("未审批");
            applyFileService.addApplyFile(applyFile);
        }
        return "forward:/to_home_page?page=1&homePage=10";
    }

    @RequestMapping("/to_look_file")
    @ResponseBody
    public ApplyFile lookFile(int applyId,HttpSession session){
        String loginName=(String)session.getAttribute("loginName");
        this.user= userService.findUserByLoginName(loginName);
        ApplyFile applyFile= applyFileService.findFileByApplyId(applyId);
        return applyFile;
    }

    @RequestMapping("/audit_file")
    @ResponseBody
    public String auditFile(int applyId, HttpSession session){
        String loginName=(String)session.getAttribute("loginName");
        this.user= userService.findUserByLoginName(loginName);
        ApplyFile applyFile= applyFileService.findFileByApplyId(applyId);
        applyFile.setStats("已审批");
        applyFileService.updateApplyFile(applyFile);
        File file=new File();
        file.setFileId(0);
        file.setFileName(applyFile.getFileName());
        file.setUserName(applyFile.getApplyUser());
        file.setFileSize(applyFile.getFileSize());
        file.setText(applyFile.getText());
        file.setCreateTime(new Date());
        file.setCorrTime(new Date());
        int res= fileService.addFile(file);
        int maxFileId=applyFileService.findMaxFileId();
        applyFileService.addApplyId_FileId(new ApplyId_FileId(applyFile.getApplyId(),maxFileId));
        AuditFileUser auditFileUser=new AuditFileUser();
        auditFileUser.setApplyFile(applyFile);
        auditFileUser.setAuditUser(user.getUserName());
        auditFileUser.setAuditTime(new Date());
        int res1=applyFileService.addMessToAuditUserFile(auditFileUser);
        return res+res1 ==2 ? "SUCCESS" : "FAIL";
    }

}
