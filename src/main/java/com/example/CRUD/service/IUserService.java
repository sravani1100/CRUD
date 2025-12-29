package com.example.CRUD.service;

import com.example.CRUD.modal.User;
import com.example.CRUD.repository.IUserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface IUserService {

    Optional<User> addUser(User user);
    List<User> getAllUser();
    void deleteById(Long userId);

}
