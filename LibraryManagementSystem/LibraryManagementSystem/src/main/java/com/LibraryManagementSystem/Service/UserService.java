package com.LibraryManagementSystem.Service;

import com.LibraryManagementSystem.Dto.UserDao;
import com.LibraryManagementSystem.Entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    UserDao userDao;


    public List<User> getAllUsers(){
        return userDao.findAll();
    }

    public User save(User user){
        return userDao.save(user);
    }

    public User updateUser(Long id, User user){
        User existingUser = userDao.findById(id).orElseThrow(()-> new RuntimeException("User not found with id " + id));

        existingUser.setName(user.getName());

        return userDao.save(existingUser);
    }

    public void deleteUser(Long id){
        userDao.deleteById(id);
    }
}
