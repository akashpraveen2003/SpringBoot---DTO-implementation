package com.example.ecom_application.Controller;


import com.example.ecom_application.Service.UserService;
import com.example.ecom_application.dto.UserRequest;
import com.example.ecom_application.dto.UserResponse;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
// @RequestMapping("/api/users") declared as class level variable where instead of repeating the same code, we can use this to reduce redundancy
public class UserController {
    @Autowired
   private UserService userService;


    @GetMapping("/api/users/{id}") // Getdata
    public Optional<UserResponse> fetchUser(@PathVariable long id) {
        return userService.getUser(id);
    }

    @GetMapping("/api/users")
    //@RequestMapping(value = "/api/users", method = RequestMethod.GET)
    public List<UserResponse> fetchUsers() {
        return userService.getUsers();
    }
    @PostMapping("/api/users") // new data
    public String addNewUser(@RequestBody UserRequest user) {
        userService.addUser(user);
        return "User added successfully";
    }
    @PutMapping("/api/users/{id}") // update
    public String updateUser(@PathVariable long id,@RequestBody UserRequest userRequest) {
        return userService.updateUser(id,userRequest);
    }
    @DeleteMapping("/api/users/{id}") //delete
    public String deleteUser(@PathVariable long id) {
         return userService.deleteUser(id);
    }

    @GetMapping("api/userss")
    public UserRequest getUserWithName(@RequestParam String firstName,@RequestParam String lastName) {
        return userService.getUserWithName(firstName,lastName);
    }
}
/*@GetMapping("api/users/{firstName}/{lastName}")
public User getUserWithName(@PathVariable String firstName,@PathVariable String lastName) {
    return userService.getUserWithName(firstName,lastName);
}*/