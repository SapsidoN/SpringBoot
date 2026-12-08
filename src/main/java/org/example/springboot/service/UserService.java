package org.example.springboot.service;

import org.example.springboot.entity.User;

import java.util.List;

public interface UserService {

    void createUser(User user);

    User getUser(Long id);

    List<User> getAllUsers();

    void updateUser(User user);

    void deleteUser(Long id);
}
