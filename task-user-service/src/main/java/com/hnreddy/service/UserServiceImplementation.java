package com.hnreddy.service;

import com.hnreddy.config.JwtProvider;
import com.hnreddy.modal.User;
import com.hnreddy.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImplementation implements UserService {

    @Autowired
    private UserRepository userRepository;


    @Cacheable("usersByEmail")
    public Optional<User> findByEmail(String email) {
        return Optional.of(userRepository.findByEmail(email));
    }
    @Override
    public User getUserProfile(String jwt) {
       String email= JwtProvider.getEmailFromJwtToken(jwt);
     return userRepository.findByEmail(email);
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }
    public User login(String email, String password) {
        User user = userRepository.findByEmail(email);
      return userRepository.findByEmail(email);
    }
}
