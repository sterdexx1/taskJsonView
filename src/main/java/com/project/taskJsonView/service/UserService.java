package com.project.taskJsonView.service;


import com.project.taskJsonView.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    Optional<User> getUserById(int id);
    List<User> getAllUsers();
    void addNewUser(User user);
    void deleteUserById(int id);
    void updateUser(User user);
}
