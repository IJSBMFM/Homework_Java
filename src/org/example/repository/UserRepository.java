package org.example.repository;

import org.example.domain.User;
import org.example.exception.UserAlreadyExistsException;
import org.example.exception.UserNotFoundException;

import java.util.HashMap;
import java.util.Map;

public class UserRepository {
    private final Map<String, User> storage = new HashMap<>();

    public void save(User user) {
        if (storage.containsKey(user.getLogin())) {
            throw new UserAlreadyExistsException("Пользователь с таким логином уже существует");
        }
        storage.put(user.getLogin(), user);
    }

    public User findByLogin(String login) {
        User user = storage.get(login);
        if (user == null) {
            throw new UserNotFoundException("Пользователь не найден");
        }
        return user;
    }

    public boolean existsByLogin(String login) {
        return storage.containsKey(login);
    }
}