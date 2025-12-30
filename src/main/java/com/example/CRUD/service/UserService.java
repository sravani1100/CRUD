package com.example.CRUD.service;

import com.example.CRUD.exception.UserNotFoundException;
import com.example.CRUD.modal.User;
import com.example.CRUD.repository.IUserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService implements IUserService{

    private final IUserRepository userRepository;

    public UserService(IUserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Override
    public User createUser(User user) {
        Optional<User> userOptional = userRepository.findUserById(user.getId());
        if(userOptional.isEmpty()){
            return userRepository.save(user);
        }
        return userOptional.get();
    }

    @Override
    public User getSingleUser(Long userId) throws UserNotFoundException {
        Optional<User> user = userRepository.findUserById(userId);
        if(user.isEmpty()){
            throw new UserNotFoundException("User not found");
        }
        return user.get();
    }


    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public User getUserByName(String name) throws UserNotFoundException {
        Optional<User> user = userRepository.findUserByName(name);
        if(user.isEmpty()){
            throw new UserNotFoundException("user not found");
        }
        return user.get();
    }

    @Override
    public User updateUserById(User user,Long userId) throws UserNotFoundException {
        Optional<User> userOptional = userRepository.findUserById(userId);
        if(userOptional.isEmpty()){
            throw new UserNotFoundException("user not found");
        }

        userOptional.get().setName(user.getName());
        userOptional.get().setPhoneNumber(user.getPhoneNumber());
        userOptional.get().setGender(user.getGender());

        return userRepository.save(userOptional.get());
    }

    @Override
    public void deleteById(Long userId) {
        userRepository.deleteById(userId);
    }
}
