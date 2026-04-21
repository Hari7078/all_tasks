package com.hnreddy.service;


import com.hnreddy.modal.User;

import java.util.List;

public interface UserService {


    public User getUserProfile (String jxwt);

public  List<User> getAllUser();



}
