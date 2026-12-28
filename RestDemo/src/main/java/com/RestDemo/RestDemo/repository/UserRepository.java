package com.RestDemo.RestDemo.repository;

import com.RestDemo.RestDemo.dto.CreatUserDto;
import com.RestDemo.RestDemo.dto.UserDto;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Repository
public class UserRepository {
    List<UserDto> users = new ArrayList<>();

    public UserRepository() {
        users.add(new UserDto(UUID.randomUUID().toString(), "Giyan", "Giyan@Doremon.com"));
        users.add(new UserDto(UUID.randomUUID().toString(), "Suniyo", "Suniyo@Doremon.com"));
        users.add(new UserDto(UUID.randomUUID().toString(), "Shizuka", "Shizuka@Doremon.com"));
    }

    public List<UserDto> findAll() {
        return this.users;
    }

    public UserDto findUserById(String id) {
        for (UserDto user: users){
            if(Objects.equals(user.getId(), id)){
                return user;
            }
        }
        return null;
    }

    public UserDto save(CreatUserDto creatUserDto) {
        UserDto user = new UserDto(UUID.randomUUID().toString(), creatUserDto.getName(), creatUserDto.getEmail());
        users.add(user);
        return user;
    }

    public UserDto update(CreatUserDto updateUserDto, String id) {
        for(UserDto user: users){
            if(user.getId().equals(id)){
                user.setEmail(updateUserDto.getEmail());
                user.setName(updateUserDto.getName());
                return user;
            }
        }
        return null;
    }

    public void deleteUserById(String id) {
        users.removeIf(userDto -> userDto.getId().equals(id));
    }
}
