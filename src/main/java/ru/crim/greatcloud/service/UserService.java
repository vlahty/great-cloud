package ru.crim.greatcloud.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import ru.crim.greatcloud.entity.UserEntity;

import java.util.Optional;
import java.util.UUID;

public interface UserService extends UserDetailsService {

    Optional<UserEntity> findUserById(UUID id);
    Optional<UserEntity> findUserByLogin(String login);
    Iterable<UserEntity> findAll();
    UserEntity createUser(String login, String password);
    void updateUser(UUID id, String login, String password);
    void deleteUser(UUID id);

}
