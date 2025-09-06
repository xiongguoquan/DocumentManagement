package com.example.documentmanagement.mapper;

import com.example.documentmanagement.po.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserMapper {
    User findUserByLoginName(String loginName);
    List<User> findAllUsers();
    int addUser(User user);
    int updateUser(User user);
    int deleteUserByUserId(int userId);
    User findUserByUserId(int userId);
    int resetPassword(int userId);
    int updatePassword(User user);

}