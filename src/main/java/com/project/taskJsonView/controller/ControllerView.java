package com.project.taskJsonView.controller;

import com.fasterxml.jackson.annotation.JsonView;
import com.project.taskJsonView.entity.User;
import com.project.taskJsonView.service.UserService;
import com.project.taskJsonView.view.Views;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@Controller
@RequestMapping("/")
public class ControllerView {

    @Autowired
    private UserService userService;

    @GetMapping("/users/{id}")
    @JsonView(Views.UserDetails.class)
    public ResponseEntity<User> findUserById(@PathVariable("id") int id){
        return userService.getUserById(id)
                .map(user -> new ResponseEntity<>(user,HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/users")
    @JsonView(Views.UserSummary.class)
    public ResponseEntity<List<User>> findAll(){
        return new ResponseEntity<>(userService.getAllUsers(),HttpStatus.OK);
    }

    @PostMapping("/users")
    @ResponseBody
    public String addNewUser(@RequestBody @Valid User user){
        userService.addNewUser(user);
        return "User with id " + user.getId() + " is added";
    }

    @PutMapping("/users")
    @ResponseBody
    public String updateUser(@RequestBody @Valid User user){
        userService.updateUser(user);
        return "User with id " + user.getId() + " is updated";
    }

    @DeleteMapping("/users/{id}")
    @ResponseBody
    public String deleteUserById(@PathVariable("id") int id){
        userService.deleteUserById(id);
        return "User with id " + id + " is deleted";
    }
}
