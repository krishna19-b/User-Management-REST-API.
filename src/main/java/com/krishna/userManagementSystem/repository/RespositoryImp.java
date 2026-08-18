package com.krishna.userManagementSystem.repository;

import com.krishna.userManagementSystem.model.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Optional;

@Repository
public class RespositoryImp {

    ArrayList<User> users = new ArrayList<>();

    // Add User
    public void addUser(User user) {
        users.add(user);
    }

    // Get All Users
    public ArrayList<User> getUsers() {
        return users;
    }

    // Update User
    public Optional<User> updateUser(User user) {

        for (int i = 0; i < users.size(); i++) {

            if (users.get(i).getId() == user.getId()) {

                users.set(i, user);

                return Optional.of(user);
            }
        }

        return Optional.empty();
    }

    // Get User By Id
    public User getUserById(int id) {

        for (User u : users) {

            if (u.getId() == id) {
                return u;
            }
        }

        return null;
    }

    // Delete User
     public void deleteUserById(int id) {
        Iterator<User> iterator = users.iterator();
        while(iterator.hasNext()) {
            User u = iterator.next();
            if(u.getId() == id) {
                iterator.remove();
            }
        }
     }
}