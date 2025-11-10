package com.gahoccode.sba301.restfulapihibernate.service;

import com.gahoccode.sba301.restfulapihibernate.entity.User;

import java.util.Optional;

public interface UserService {
    boolean registerUser(String username, String password);
    Optional<User> findByUsername(String username);
    boolean validatePassword(String rawPassword, String encodedPassword);
}
