package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User addUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public User updateUser(Long id, User user) {
        User existing = getUserById(id);
        existing.setUsername(user.getUsername());
        existing.setEmail(user.getEmail());
        existing.setRole(user.getRole());
        existing.setPhoneNumber(user.getPhoneNumber());
        return userRepository.save(existing);
    }
}












// package com.examly.springapp.service;

// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import com.examly.springapp.model.User;
// import com.examly.springapp.repository.UserRepository;

// @Service
// public class UserServiceImpl implements UserService {

//     @Autowired
//     private UserRepository userRepository;

//     @Override
//     public User addUser(User user) {
//         return userRepository.save(user);
//     }

//     @Override
//     public List<User> getAllUsers() {
//         return userRepository.findAll();
//     }

//     @Override
//     public User getUserById(long id) {
//         return userRepository.findById(id).orElse(null);
//     }

//     @Override
//     public User updateUser(Long id, User user) {
//         user.setUserId(id);
//         return userRepository.save(user);
//     }
// }


// // package com.examly.springapp.service;

// // import org.springframework.beans.factory.annotation.Autowired;
// // import org.springframework.stereotype.Service;

// // import com.examly.springapp.model.User;
// // import com.examly.springapp.repository.UserRepository;

// // @Service
// // public class UserServiceImpl {
// //     @Autowired
// //     private UserRepository userRepo;
// //     @Override
// //     public User addUser(User user){
// //         return userRepo.save(user);
// //     }


// // }
