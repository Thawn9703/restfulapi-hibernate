package com.gahoccode.sba301.restfulapihibernate.repository;

import com.gahoccode.sba301.restfulapihibernate.entity.User;

import java.util.Optional;

public interface UserRepository {
    void save(User user);
    Optional<User> findByUsername(String username);
}
