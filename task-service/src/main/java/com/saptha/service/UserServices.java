package com.saptha.service;

import com.saptha.modal.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "user-service", url = "http://localhost:7079")
public interface UserServices {
    @GetMapping("/api/users/profile")
    public UserDto getUserProfle(@RequestHeader("Authorization") String jwt);


}
