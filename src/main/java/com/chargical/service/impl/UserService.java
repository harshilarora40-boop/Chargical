package com.chargical.service.impl;

import com.chargical.entity.Users;

import java.util.List;

public interface UserService {
    Users addUser(Users users);
    List<Users> getAllUsers();
    Users getUserById(Integer id);
    Users getUserByEmail(String email);
    Users updateUser(Integer id, Users users);
    void deleteUser(Integer id);
}
