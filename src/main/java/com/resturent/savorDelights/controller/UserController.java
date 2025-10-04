package com.resturent.savorDelights.controller;

import com.resturent.savorDelights.Model.ResponseModel;
import com.resturent.savorDelights.dto.LoginDto;
import com.resturent.savorDelights.dto.UserDto;
import com.resturent.savorDelights.repo.UserRepository;
import com.resturent.savorDelights.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/savor/delights/user")
public class UserController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private UserService userService;

    @PostMapping("/")
    public ResponseModel saveUser(@RequestBody UserDto userDto) {
        return userService.saveUser(userDto);
    }

    @GetMapping("/")
    public ResponseModel getAllUsers() {
        return userService.getAllUsers();
    }

    @PutMapping("/")
    public ResponseModel updateUser(@RequestBody UserDto userDto) {
        return userService.updateUser(userDto);
    }

    @PatchMapping("/{id}")
    public ResponseModel blockUser(@PathVariable Long id) {
        return userService.blockUser(id);
    }

    @GetMapping("/{id}")
    public ResponseModel getUserById(@PathVariable long id) {
        return userService.userFindById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseModel deleteUser(@PathVariable long id) {
        return userService.deleteUser(id);
    }

    @PostMapping("/login")
    public ResponseEntity<ResponseModel> LoginUser(@RequestBody LoginDto loginDto) {
        return userService.UserLogin(loginDto);
    }



}



