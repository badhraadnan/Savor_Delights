package com.resturent.savorDelights.service;


import com.resturent.savorDelights.Model.ResponseModel;
import com.resturent.savorDelights.dto.LoginDto;
import com.resturent.savorDelights.dto.UserDto;
import org.springframework.http.ResponseEntity;

public interface UserService {
    ResponseModel saveUser(UserDto userDto);
    ResponseModel getAllUsers();
    ResponseModel updateUser(UserDto userDto);
    ResponseModel blockUser(long id);
    ResponseModel userFindById(long id);
    ResponseModel deleteUser(long id);
    ResponseEntity<ResponseModel> UserLogin(LoginDto loginDto);
}
