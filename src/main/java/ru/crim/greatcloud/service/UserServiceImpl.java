package ru.crim.greatcloud.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.crim.greatcloud.entity.UserEntity;
import ru.crim.greatcloud.repository.UserRepository;

import java.util.Collections;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public Optional<UserEntity> findUserById(UUID id) {
        return repository.findById(id);
    }

    @Override
    public Optional<UserEntity> findUserByLogin(String login) {
        return repository.findByLogin(login);
    }

    @Override
    public Iterable<UserEntity> findAll() {
        return repository.findAll();
    }

    @Override
    public UserEntity createUser(String login, String password) {
        var encodedPassword = passwordEncoder.encode(password);
        return repository.save(new UserEntity(null, login, encodedPassword));
    }

    @Override
    @Transactional
    public void updateUser(UUID id, String login, String password) {
        repository.findById(id).ifPresentOrElse(
                userEntity -> {
                    userEntity.setLogin(login);
                    userEntity.setPassword(password);
                }, () -> {
                    throw new NoSuchElementException();
                }
        );

    }

    @Override
    public void deleteUser(UUID id) {
        repository.removeUserEntityById(id);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        return findUserByLogin(username).map(userEntity -> new User(
                userEntity.getLogin(),
                userEntity.getPassword(),
                Collections.singleton(new SimpleGrantedAuthority("ROLE_MANAGER"))
        )).orElseThrow(() -> new UsernameNotFoundException("user doesn't exist"));
    }
}
