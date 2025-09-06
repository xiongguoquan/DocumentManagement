package com.example.documentmanagement.controller;

import com.example.documentmanagement.mapper.DownloadFileMapper;
import com.example.documentmanagement.mapper.UserMapper;
import com.example.documentmanagement.po.*;
import com.example.documentmanagement.service.*;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
public class MenuController {
    @Autowired
    private UserService userService;
    @Autowired
    private DownloadFileMapper downloadFileMapper;
    @Autowired
    private FileService fileService;
    @Autowired
    private RecentFileService recentFileService;
    @Autowired
    private RecycleFileService recycleFileService;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    ApplyFileService applyFileService;
    private String loginName;

    @RequestMapping("/to_home_page")
    public String toHomePage(int page, int homePage, HttpSession session, Model model){
        session.setAttribute("homePage", homePage);
        loginName = (String)session.getAttribute("loginName");
        fileService.init(loginName);
        System.out.println("Menu里的loginName："+loginName);
        getData(page, homePage, model);
        return "home_page";
    }
    @RequestMapping("/to_logout")       // 注销
    public String toLogout(HttpSession session){
        session.removeAttribute("loginName");
        session.removeAttribute("roleId");
        return "user/login";
    }
    private void getData(int page, int homePage, Model model){
        int pageSize = 10;
        PageHelper.startPage(page, pageSize);
        switch (homePage){
            case 1: // 用户数据
                List<User> userList = userService.findAllUsers();
                PageInfo<User> pageInfo = new PageInfo<>(userList);
                model.addAttribute("pageInfo", pageInfo);
                break;
            case 2: // 全部文档
                System.out.println("aaa");
                List<File> fileList = fileService.findAllFiles();
                System.out.println("bbb");
                PageInfo<File> pageInfoFile = new PageInfo<>(fileList);
                System.out.println("ccc");
                model.addAttribute("pageInfo", pageInfoFile);
                break;
            case 3: // 最近上传文档
                //int userId = userMapper.findUserIdByLoginName(loginName);
                List<RecentFile> recentFileList = recentFileService.findAllRecentFiles();
                PageInfo<RecentFile> pageInfoRecentFile = new PageInfo<>(recentFileList);
                model.addAttribute("pageInfo", pageInfoRecentFile);
                break;
            case 4: // 回收站
                List<RecycleFile> recycleFileList = recycleFileService.findAllRecycleFiles();
                PageInfo<RecycleFile> pageInfoRecycleFile= new PageInfo<>(recycleFileList);
                model.addAttribute("pageInfo", pageInfoRecycleFile);
                break;
            case 5: // 教师待审批文档
                List<ApplyFile> applyFileList = applyFileService.findApplyFilesByStats("未审批");
                PageInfo<ApplyFile> pageInfoApplyFile = new PageInfo<>(applyFileList);
                model.addAttribute("pageInfo", pageInfoApplyFile);
                break;
            case 6: // 教师已审批文档
                List<AuditFileUser> auditFileUserList = applyFileService.findAllAuditedFile("已审批");
                System.out.println("auditFileUserList is empty: " + auditFileUserList.isEmpty());
                for (AuditFileUser auditFileUser : auditFileUserList) {
                    if (auditFileUser.getApplyFile() != null) {
                        System.out.println("ApplyFile applyId: " + auditFileUser.getApplyFile().getApplyId());
                        System.out.println("ApplyFile fileName: " + auditFileUser.getApplyFile().getFileName());
                        System.out.println("ApplyFile applyUser: " + auditFileUser.getApplyFile().getApplyUser());
                        System.out.println("ApplyFile fileSize: " + auditFileUser.getApplyFile().getFileSize());
                        System.out.println("ApplyFile applyTime: " + auditFileUser.getApplyFile().getApplyTime());
                        System.out.println("ApplyFile stats: " + auditFileUser.getApplyFile().getStats());
                    }
                    System.out.println("AuditFileUser auditUser: " + auditFileUser.getAuditUser());
                    System.out.println("AuditFileUser auditTime: " + auditFileUser.getAuditTime());
                }
                PageInfo<AuditFileUser> pageInfoApplyFile1 = new PageInfo<>(auditFileUserList);
                model.addAttribute("pageInfo", pageInfoApplyFile1);
                break;
            case 7: // 学生的全部文档
                List<File> studentFileList = fileService.findAllFiles();
                PageInfo<File> pageInfoFile_student = new PageInfo<>(studentFileList);
                model.addAttribute("pageInfo", pageInfoFile_student);
                break;
            case 8: // 下载文档
                User user=userMapper.findUserByLoginName(loginName);
                int userId = user.getUserId();
                List<DownloadFile> downloadFileList = downloadFileMapper.findDownloadFilesByUserId(userId);
                PageInfo<DownloadFile> pageInfoDownloadFile = new PageInfo<>(downloadFileList);
                System.out.println("MenuConasknkewkdewkdwkkw");
                for (DownloadFile downloadFile:downloadFileList){
                    System.out.println(downloadFile.toString());
                }
                model.addAttribute("pageInfo", pageInfoDownloadFile);
                break;
            case 9: // 修改密码
                break;
            case 10: // 学生申请上传文档
                User user1=userService.findUserByLoginName(loginName);
                List<ApplyFile> applyFileList2 = applyFileService.findFileByApplyUser(user1.getUserName());
                PageInfo<ApplyFile> pageInfoApplyingFile = new PageInfo<>(applyFileList2);
                model.addAttribute("pageInfo", pageInfoApplyingFile);
        }
    }
}
