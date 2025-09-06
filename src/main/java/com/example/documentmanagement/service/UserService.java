package com.example.documentmanagement.service;

import com.example.documentmanagement.po.User;

import java.util.List;

public interface UserService {
    User findUserByLoginName(String loginName);
    List<User> findAllUsers();
    int addUser(User user);
    int  updateUser(User user);
    int deleteUserByUserId(int userId);
    User findUserByUserId(int userId);
    boolean isValidatedUser(User user, int roleId);
    boolean registerUser(User user);
    int resetPassword(int userId);
    int updatePassword(String oldPassword, String newPassword, String loginName);
}