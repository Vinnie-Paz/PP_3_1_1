package ru.romanov.springtest.service;



import ru.romanov.springtest.model.User;

import java.util.List;

public interface UserService {

    List<User> getAllUsers();

    void saveUser(User user);

    User update(Long id);

    void deleteUser(Long id);
}