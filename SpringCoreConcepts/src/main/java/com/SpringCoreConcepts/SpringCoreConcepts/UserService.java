package com.SpringCoreConcepts.SpringCoreConcepts;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    DataBase dataBase;
    public UserService(){
        this.dataBase = dataBase;
    }
    public void saveUser (String user){
        System.out.println("UserService is saving user");
        dataBase.save(user);
    }
}
