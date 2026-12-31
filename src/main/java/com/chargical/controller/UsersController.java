package com.chargical.controller;

import com.chargical.entity.Users;
import com.chargical.service.impl.UserService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@AllArgsConstructor
public class UsersController {

    UserService userService;

    // 1. Add User
    @PostMapping
    public ResponseEntity<Users> addUser(
            @Valid @RequestBody Users users) {

        Users savedUser = userService.addUser(users);

        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Users>> getAllUsers() {

        return ResponseEntity.ok(userService.getAllUsers());
    }

    // 3. Get User By ID
    @GetMapping("/{id}")
    public ResponseEntity<Users> getUserById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(userService.getUserById(id));
    }

    // 4. Get User By Email
    @GetMapping("/email")
    public ResponseEntity<Users> getUserByEmail(
            @RequestParam String email) {

        return ResponseEntity.ok(userService.getUserByEmail(email));
    }

    // 5. Update User
    @PutMapping("/{id}")
    public ResponseEntity<Users> updateUser(
            @PathVariable Integer id,
            @Valid @RequestBody Users users) {

        return ResponseEntity.ok(userService.updateUser(id, users));
    }

    // 6. Delete User
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(
            @PathVariable Integer id) {

        userService.deleteUser(id);

        return ResponseEntity.noContent().build();
    }
}