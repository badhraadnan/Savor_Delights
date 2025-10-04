package com.resturent.savorDelights.service.IMPL;

import com.resturent.savorDelights.Enum.Status;
import com.resturent.savorDelights.Model.ResponseModel;
import com.resturent.savorDelights.dto.LoginDto;
import com.resturent.savorDelights.dto.UserDto;
import com.resturent.savorDelights.entity.User;
import com.resturent.savorDelights.repo.UserRepository;
import com.resturent.savorDelights.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class userServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepo;


    @Override
    public ResponseModel saveUser(UserDto userDto) {
        try {
            Optional<User> existUser = userRepo.findByEmail(userDto.getEmail());

            if (existUser.isEmpty()) {
                User user = UserDto.toEntity(userDto);
                User savedUser = userRepo.save(user);

                return new ResponseModel(
                        HttpStatus.OK,
                        UserDto.toDto(savedUser),
                        "User added successfully"
                );
            } else {
                return new ResponseModel(
                        HttpStatus.BAD_REQUEST,
                        null,
                        "User with this email already exists"
                );
            }
        } catch (Exception e) {
            return new ResponseModel(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    null,
                    "An error occurred while saving user "
            );
        }
    }


    //Get All Users
    @Override
    public ResponseModel getAllUsers() {
        List<User> user = userRepo.findAllByStatus(Status.ACTIVE);

        if (user != null) {
            List<UserDto> dto = user.stream()
                    .map(UserDto::toDto)
                    .toList();

            return new ResponseModel(HttpStatus.OK, dto, "Success");
        }
        return null;
    }

    @Override
    public ResponseModel updateUser(UserDto userDto) {
        try {
            Optional<User> existUser = userRepo.findByUserIdAndStatus(userDto.getUserId(), Status.ACTIVE);
            //Optional<User> User =userDAO.findByEmailORMobile(userDto.getEmail(), userDto.getMobile());
            if (existUser.isPresent()) {
                //  User user = existUser.get();

                UserDto.updateUser(userDto, existUser.get());
                User saveUser = userRepo.save(existUser.get());

                return new ResponseModel(HttpStatus.OK, UserDto.toDto(saveUser), "User Updated Successfully");
            } else {
                return new ResponseModel(HttpStatus.NOT_FOUND, null, "User Not Exist");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "User Not Updated due to Some Error");
        }
    }

    @Override
    public ResponseModel blockUser(long id) {
        try {
            Optional<User> existUser = userRepo.findById(id);

            if (existUser.isPresent()) {
                User user = existUser.get();

                if (user.getStatus() == Status.ACTIVE) {
                    user.setStatus(Status.INACTIVE);
                } else {
                    user.setStatus(Status.ACTIVE);
                }
                userRepo.save(user);
                return new ResponseModel(HttpStatus.OK, null, "User Block Successfully");
            }
            return new ResponseModel(HttpStatus.NOT_FOUND, null, "User Not Exist");
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "User Not Block Due to Some Error");
        }
    }

    @Override
    public ResponseModel userFindById(long id) {
        try {
            Optional<User> existUser = userRepo.findByUserIdAndStatus(id, Status.ACTIVE);
            if (existUser.isPresent()) {
                User user = existUser.get();
                return new ResponseModel(HttpStatus.OK, UserDto.toDto(user), "User Found");
            }
            return new ResponseModel(HttpStatus.NOT_FOUND, null, "User Not Found");
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "User Not Founded Due to Some Error");
        }
    }

    @Override
    public ResponseModel deleteUser(long id) {
        try {
            Optional<User> existUser = userRepo.findById(id);
            if (existUser.isPresent()) {
                userRepo.deleteById(id);
                return new ResponseModel(HttpStatus.OK, null, "User Deleted Successfully");
            } else {
                return new ResponseModel(HttpStatus.NOT_FOUND, null, "User Not Exist");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "User Not Deleted Due to some Error");
        }
    }

    @Override
    public ResponseEntity<ResponseModel> UserLogin(LoginDto loginDto) {
        Optional<User> existUser = userRepo.findByEmailAndPasswordAndStatus(loginDto.getEmail(), loginDto.getPassword(), Status.ACTIVE);

        if (existUser.isPresent()) {
            User user = existUser.get();
            ResponseModel response = new ResponseModel(HttpStatus.OK, UserDto.toDto(user), "User Login Successfully");
            return ResponseEntity.ok(response);
        } else {
            ResponseModel response = new ResponseModel(HttpStatus.NOT_FOUND, null, "User Credential Not Found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

    }

}
