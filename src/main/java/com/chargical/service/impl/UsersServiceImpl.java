package com.chargical.service.impl;

import com.chargical.entity.Role;
import com.chargical.entity.Users;
import com.chargical.exception.ResourceNotFoundException;
import com.chargical.repository.UsersRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;


@Service
@AllArgsConstructor
public class UsersServiceImpl implements UserService{
    UsersRepository usersrepository;
    @Override
    public Users addUser(Users users) {
        // 1. Check user object
        if (users == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "User data cannot be null");
        }
        // 2. Validate name
        if (users.getName() == null || users.getName().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Name is required");
        }
        // 3. Validate email
        if (users.getEmail() == null || users.getEmail().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Email is required");
        }

        String email = users.getEmail().trim().toLowerCase();
        users.setEmail(email);
        // 4. Check duplicate email
        if (usersrepository.existsByEmail(email)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Email already registered");
        }
        // 5. Validate password
        if (users.getPassword() == null || users.getPassword().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Password is required");
        }
        users.setRole(Role.USER);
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

    @Override
    public Users getUserByEmail(String email) {

        if (email == null || email.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Email is required");
        }
        String normalizedEmail = email.trim().toLowerCase();
        return usersrepository.findByEmail(normalizedEmail)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with email: " + normalizedEmail
                        )
                );
    }

    @Override
    public Users updateUser(Integer id, Users users) {
        // 1. Check user object
        if (users == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "User data cannot be null");
        }
        // 2. Find existing user
        Users existingUser = usersrepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found: " + id));

        // 3. Validate name
        if (users.getName() == null || users.getName().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Name is required");
        }
        // 4. Validate email
        if (users.getEmail() == null || users.getEmail().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Email is required");
        }
        // 5. Normalize email
        String email = users.getEmail().trim().toLowerCase();

        // 6. Check duplicate email
        if (!email.equalsIgnoreCase(existingUser.getEmail())
                && usersrepository.existsByEmail(email)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Email already registered");
        }
        // 7. Update user details
        existingUser.setName(users.getName().trim());
        existingUser.setEmail(email);
        // 8. Save updated user
        return usersrepository.save(existingUser);
    }

    @Override
    public void deleteUser(Integer id) {
        // 1. Find existing user
        Users users = usersrepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found: " + id)
                );
        // 2. Delete user
        usersrepository.delete(users);
    }
}
