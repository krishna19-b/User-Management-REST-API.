package com.krishna.userManagementSystem.service;

import com.krishna.userManagementSystem.model.User;

import java.util.List;

public interface UserService {
    void addUser(User user);
    List<User> getUsers();
    User updateUser(User user);
    void deleteUser(int id);
    User getUser(int id);
}
