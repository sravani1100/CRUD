package com.example.CRUD.repository;

import com.example.CRUD.modal.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IUserRepository extends JpaRepository<User, Long> {

    List<User> findAll();
    Optional<User> findUserById(Long userId);
    Optional<User> findUserByName(String name);
    User save(User user);
    void deleteById(Long userId);
}
