package com.resturent.savorDelights.dto;

import com.resturent.savorDelights.Enum.Status;
import com.resturent.savorDelights.entity.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {

    private long userId;

    private String firstName;


    private String email;

    private String password;


    private String gender;

    private Status status;


    public static User toEntity(UserDto userDto){
        return User.builder()
                .firstName(userDto.getFirstName())
                .email(userDto.getEmail())
                .password(userDto.getPassword())
                .gender(userDto.getGender())
                .status(Status.ACTIVE)
                .build();
    }

    public static UserDto toDto(User user){
        return UserDto.builder()
                .userId(user.getUserId())
                .firstName(user.getFirstName())
                .email(user.getEmail())
                .password(user.getPassword())
                .gender(user.getGender())
                .status(user.getStatus())
                .build();
    }

    public static void updateUser(UserDto userDto, User user) {
        if (userDto.getFirstName() != null) {
            user.setFirstName(userDto.getFirstName());
        }

        if (userDto.getEmail() != null) {
            user.setEmail(userDto.getEmail());
        }
        if (userDto.getPassword() != null) {
            user.setPassword(userDto.getPassword());
        }

        if (userDto.getGender() != null) {
            user.setGender(userDto.getGender());
        }
        user.setUpdatedAt(LocalDateTime.now());
    }

}
