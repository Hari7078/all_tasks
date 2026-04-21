package com.saptha.controller;

import com.saptha.modal.Task;
import com.saptha.modal.TaskStatus;
import com.saptha.modal.UserDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class HomeController {

    @GetMapping("/tasks")
    public ResponseEntity<String> getAssignedUserTask(){

        return  new ResponseEntity<>("welcome to task services",HttpStatus.OK);
    }
}
