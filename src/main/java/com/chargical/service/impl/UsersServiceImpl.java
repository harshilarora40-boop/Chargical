package com.chargical.service.impl;

import com.chargical.entity.Users;
import com.chargical.exception.ResourceNotFoundException;
import com.chargical.repository.UsersRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UsersServiceImpl implements UserService{
    UsersRepository usersrepository;
    @Override
    public Users addUser(Users users) {

        return usersrepository.save(users);
    }

    @Override
    public List<Users> getAllUsers() {
        return usersrepository.findAll();
    }

    @Override
    public Users getUserById(Integer id) {
        return usersrepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("User not found "+ id));
    }
}
