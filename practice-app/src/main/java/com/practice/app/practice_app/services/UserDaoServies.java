package com.practice.app.practice_app.services;


import com.practice.app.practice_app.model.Users;
import org.apache.catalina.User;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Component
public class UserDaoServies {

    private static List<Users> userList =  new ArrayList<>();
    private static Integer idCounter = 0;
    public UserDaoServies() {
    }


    static{
        userList.add(new Users(++idCounter,"Adam", LocalDate.now().minusYears(30)));
        userList.add(new Users(++idCounter,"Eve",LocalDate.now().minusYears(25)));
        userList.add(new Users(++idCounter,"Jim",LocalDate.now().minusYears(20)));
    }

    public List<Users> findAllUsers() {
        return userList;
    }

    public Users findUserById(Integer id) {

        Predicate<Users> predicate = u -> u.getId().equals(id);
        return userList.stream().filter(predicate).findFirst().orElse(null);
    }

    public Users save(Users user) {
        user.setId(++idCounter);
        userList.add(user);
        return user;
    }

    public void deleteUserById(Integer id) {
        Predicate<Users> predicate = u -> u.getId().equals(id);
        userList.removeIf(predicate);
    }
}
