package com.example.CRUD.service;

import com.example.CRUD.exception.UserNotFoundException;
import com.example.CRUD.modal.User;
import org.springframework.stereotype.Service;

import java.util.List;

public interface IUserService {

    User createUser(User user);
    User getSingleUser(Long userId) throws UserNotFoundException;
    List<User> getAllUser();
    User getUserByName(String name) throws UserNotFoundException;
    User updateUserById(User user, Long userId) throws UserNotFoundException;
    void deleteById(Long userId);

}
