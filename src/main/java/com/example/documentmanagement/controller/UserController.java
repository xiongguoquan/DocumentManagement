package com.example.documentmanagement.controller;

import com.example.documentmanagement.po.Role;
import com.example.documentmanagement.po.User;
import com.example.documentmanagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/user")
public class UserController {
    @Autowired
    UserService userService;
    @RequestMapping("/to_login")
    public String toLogin(){
        return "user/login";
    }

    @RequestMapping("/to_register")
    public String toRegister(){
        return "user/register";
    }

    @RequestMapping("/login")
    public String login(User user, int roleId, HttpSession session, Model model){
        if (!userService.isValidatedUser(user, roleId)){
            model.addAttribute("login_error","登录未成功！");
            return "user/login";
        }
        System.out.println(roleId);
        session.setAttribute("loginName",user.getLoginName());
        session.setAttribute("roleId",roleId);
        int homePage = roleId > 2 ? 7 : roleId;
        return "forward:/to_home_page?page=1&homePage=" + homePage;
    }

    @RequestMapping("/register")
    @ResponseBody
    public String register(User user, Model model){
        System.out.println(user.getUserName()+"来到controller");
        boolean res = userService.registerUser(user);
        System.out.println(res);
        if (res)
            return "SUCCESS";
        return "FAIL";
    }

    @RequestMapping("/delete_user")
    @ResponseBody
    public String deleteUser(int userId){
        int res = userService.deleteUserByUserId(userId);
        System.out.println(userId);
        System.out.println(res);
        return res > 0 ? "SUCCESS" : "FAIL";
    }
/*    @RequestMapping("/batch_delete")
    @ResponseBody
    public String batchDelete(int [] userIds) {
        int res=0;
        for (int userId:userIds){
            res=userService.deleteUserByUserId(userId)+res;
        }
     if (res==userIds.length)
        return "SUCCESS";
     else
         return "FAIL";
    }*/
@PostMapping("/batch_delete")
public ResponseEntity<String> batchDelete(@RequestBody List<Integer> userIds) {
    if (userIds == null || userIds.isEmpty()) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No user IDs provided");
    }

    int res = 0;
    for (Integer userId : userIds) {
        res += userService.deleteUserByUserId(userId);
    }
    if (res == userIds.size()) {
        return ResponseEntity.ok("SUCCESS");
    } else {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("FAIL");
    }
}
    @RequestMapping("/to_edit_user")
    @ResponseBody
    public User toEditUser(int userId){
        System.out.println(userId);
        User user = userService.findUserByUserId(userId);
        System.out.println(user.toString());
        return user;
    }

    @RequestMapping("/reset_password")
    @ResponseBody
    public String resetPassword(int userId){
        int res = userService.resetPassword(userId);
        return res > 0 ? "SUCCESS" : "FAIL";
    }

    @RequestMapping("/save_user")
    public String saveUser(User user){
        System.out.println(user.toString());
        if (user.getUserId() > 0){  // 编辑

            userService.updateUser(user);
        }
        else{   // 添加
            // 新用户密码固定，角色为学生
            user.setPassword("888888");
            user.setRole(new Role(3,"学生"));
            userService.addUser(user);
        }
        return "forward:/to_home_page?page=1&homePage=1";
    }
    @RequestMapping("/modify_pwd")
    @ResponseBody
    public String modifyPwd(String originPwd, String newPwd, String loginName){
        int ret = userService.updatePassword(originPwd, newPwd, loginName);
        if (ret > 0)
            return "SUCCESS";
        return "FAIL";
    }
}