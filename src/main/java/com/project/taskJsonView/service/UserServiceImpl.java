package com.project.taskJsonView.service;

import com.project.taskJsonView.entity.User;
import com.project.taskJsonView.exception.UserExistException;
import com.project.taskJsonView.exception.UserNotFoundException;
import com.project.taskJsonView.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserRepository userRepository;

    @Transactional
    @Override
    public Optional<User> getUserById(int id) {
        if (userRepository.findUserById(id).isEmpty()){
            throw new UserNotFoundException("User with id: " + id + " - is not found");
        }
        return userRepository.findUserById(id);
    }

    @Transactional
    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Transactional
    @Override
    public void addNewUser(User user){
        if (userRepository.findUserByEmail(user.getEmail()).isPresent()){
            throw new UserExistException("User with email: " + user.getEmail() + " - is exist");
        }
        userRepository.save(user);
    }
    @Transactional
    @Override
    public void deleteUserById(int id) {
        if (!userRepository.existsById(id)){
            throw new UserNotFoundException("User not found");
        }
        userRepository.deleteById(id);
    }
    @Transactional
    @Override
    public void updateUser(User user) {
        if (!userRepository.existsById(user.getId())){
            throw new UserNotFoundException("User not found");
        }
        userRepository.save(user);
    }
}
