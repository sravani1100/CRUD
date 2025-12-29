package com.example.CRUD.service;

import com.example.CRUD.modal.User;

import java.util.List;
import java.util.Optional;

public class UserService implements IUserService{
    @Override
    public Optional<User> addUser(User user) {
        return Optional.empty();
    }

    @Override
    public List<User> getAllUser() {
        return List.of();
    }

    @Override
    public void deleteById(Long userId) {

    }
}
