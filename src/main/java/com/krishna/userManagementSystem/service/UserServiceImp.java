package com.krishna.userManagementSystem.service;

import com.krishna.userManagementSystem.model.User;
import com.krishna.userManagementSystem.repository.RespositoryImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class UserServiceImp implements UserService {
   @Autowired
   RespositoryImp respositoryImp;
    public void addUser(User user) {
      respositoryImp.addUser(user);
    }

    public List<User> getUsers() {
        return respositoryImp.getUsers();
    }

    public User updateUser(User user) {
        return respositoryImp.updateUser(user).get();
    }

    public void deleteUser(int id) {
      respositoryImp.deleteUserById(id);
    }

    public User getUser(int id) {
        return respositoryImp.getUserById(id);
    }
}
