package com.RestDemo.RestDemo.controller;

import com.RestDemo.RestDemo.dto.CreatUserDto;
import com.RestDemo.RestDemo.dto.UserDto;
import com.RestDemo.RestDemo.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserDto> getAllUsers(){
        return this.userService.getAllUsers();
    }
    @GetMapping("/{id}")
    public UserDto getUserById(@PathVariable String id){
        return userService.getUserById(id);
    }


    @PostMapping
    public ResponseEntity<UserDto> createUser(@RequestBody CreatUserDto creatUserDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(creatUserDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUser(@RequestBody CreatUserDto updateUserDto, @PathVariable("id") String id){
        return ResponseEntity.status(HttpStatus.OK).body(userService.updateUser(updateUserDto, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUserById(@PathVariable String id){
        userService.deleteUserById(id);
        return ResponseEntity.noContent().build();
    }
}
