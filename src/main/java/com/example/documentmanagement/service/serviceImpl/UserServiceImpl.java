package com.example.documentmanagement.service.serviceImpl;

import com.example.documentmanagement.mapper.UserMapper;
import com.example.documentmanagement.mapper.UserRoleMapper;
import com.example.documentmanagement.po.DownloadFile;
import com.example.documentmanagement.po.Role;
import com.example.documentmanagement.po.User;
import com.example.documentmanagement.service.ApplyFileService;
import com.example.documentmanagement.service.DownloadFileService;
import com.example.documentmanagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private UserRoleMapper userRoleMapper;
    @Autowired
    private DownloadFileService downloadFileService;
    @Autowired
    private ApplyFileService applyFileService;
    @Override
    public User findUserByLoginName(String loginName) {
        return userMapper.findUserByLoginName(loginName);
    }

    @Override
    public List<User> findAllUsers() {
        return userMapper.findAllUsers();
    }

    @Override
    public int addUser(User user) {
        //user.setRoleName(new Role(3,"学生"));
        return userMapper.addUser(user);
    }

    @Override
    public int updateUser(User user) {
        User user1=userMapper.findUserByUserId(user.getUserId());
        user.setPassword(user1.getPassword());
       return userMapper.updateUser(user);
    }

    @Override
    public int deleteUserByUserId(int userId) {
        User user=userMapper.findUserByUserId(userId);
        List<DownloadFile> downloadFiles=downloadFileService.findDownloadFilesByUserId(userId);
        for (DownloadFile downloadFile:downloadFiles){
            downloadFileService.deleteFileByDownLoadId(downloadFile.getDownLoadId());
        }
        List<Integer> applyIds=applyFileService.findApplyFileByApplyUserAndStats(user.getUserName(),"未审批");
        for (int i = 0; i < applyIds.size(); i++) {
            applyFileService.deleteApplyFileByApplyId(applyIds.get(i));
            applyFileService.deleteApplyId_FileId(applyIds.get(i));
        }

        return userMapper.deleteUserByUserId(userId);
    }
    @Override
    public User findUserByUserId(int userId){
        return userMapper.findUserByUserId(userId);
    }

    @Override
    public boolean isValidatedUser(User user, int roleId){
        User dbUser = userMapper.findUserByLoginName(user.getLoginName());
        if (dbUser == null)
            return false;
        if (dbUser.getPassword().equals(user.getPassword()) && dbUser.getRole().getRoleId()==roleId)
            return true;
        return false;

    }
   public boolean registerUser(User user){
       System.out.println("来到registerUser");
        user.setRole(new Role(3,"学生"));
        return userMapper.addUser(user)==1;
   }
   public int resetPassword(int userId){
        return userMapper.resetPassword(userId);
   }

   public int updatePassword(String oldPassword, String newPassword, String loginName){
        User user=userMapper.findUserByLoginName(loginName);
        if (user.getPassword().equals(oldPassword)){
            user.setPassword(newPassword);
            return userMapper.updatePassword(user);
        }
        return 0;
    }
}