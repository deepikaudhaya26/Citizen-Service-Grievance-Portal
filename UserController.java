package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user) {
        return new ResponseEntity<>(userService.addUser(user), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id,
                                           @RequestBody User user) {
        return ResponseEntity.ok(userService.updateUser(id, user));
    }
}










// package com.examly.springapp.controller;

// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.PutMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;

// import com.examly.springapp.model.User;
// import com.examly.springapp.service.UserService;

// @RestController
// @RequestMapping("/api/users")
// public class UserController {
//     @Autowired
//     private UserService userService;

//     @PostMapping
//     public ResponseEntity<User> addUser(@RequestBody User user){
//         return new ResponseEntity<>(userService.addUser(user),HttpStatus.CREATED);
//     }

//     @GetMapping
//     public ResponseEntity<List<User>> getAllUsers(){
//         return  ResponseEntity.ok(userService.getAllUsers());
//     }


//     @GetMapping("/{id}")
//     public ResponseEntity<User> getUserById(@PathVariable long id){
//         return new ResponseEntity<>(userService.getUserById(id),HttpStatus.OK);
//     }

//     @PutMapping("/{id}")
//     public ResponseEntity<User> updateUser(@PathVariable long id, @RequestBody User user){
//         return new ResponseEntity<>(userService.updateUser(id, user),HttpStatus.OK);
//     }

// }
