package com.RestDemo.RestDemo.service;

import com.RestDemo.RestDemo.dto.CreatUserDto;
import com.RestDemo.RestDemo.dto.UserDto;
import com.RestDemo.RestDemo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public List<UserDto> getAllUsers(){
        return this.userRepository.findAll();
    }

    public UserDto getUserById(String id) {
        return userRepository.findUserById(id);
    }

    public UserDto createUser(CreatUserDto creatUserDto) {
        return userRepository.save(creatUserDto);
    }

    public UserDto updateUser(CreatUserDto updateUserDto, String id) {
        if(userRepository.findUserById(id) == null){
            return null;
        }
        return userRepository.update(updateUserDto, id);
    }

    public void deleteUserById(String id) {
        userRepository.deleteUserById(id);
    }
}
