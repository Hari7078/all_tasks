package com.saptha.task_submission_services.service;

import com.saptha.task_submission_services.model.UserDto;
import org.apache.catalina.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "USER-SERVICE",url = "http://localhost:8080/")
public interface Userservice {

@GetMapping ("/api/users/profile")
    public UserDto getUserProfile(@RequestHeader("Authorization") String jwt);

}
