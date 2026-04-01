package org.example.service;

import org.example.domain.User;
import org.example.exception.InvalidCredentialsException;
import org.example.repository.UserRepository;

public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void register(String login, String password) {
        if (login == null || login.trim().isEmpty()) {
            throw new IllegalArgumentException("Логин не может быть пустым");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Пароль не может быть пустым");
        }

        User user = new User(login, password);
        userRepository.save(user);
    }

    public User authenticate(String login, String password) {
        User user = userRepository.findByLogin(login);

        if (!user.getPassword().equals(password)) {
            throw new InvalidCredentialsException("Неверный пароль");
        }

        return user;
    }
}