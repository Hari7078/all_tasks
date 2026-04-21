package com.saptha.controller;
import com.saptha.modal.TaskStatus;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.saptha.modal.Task;
import com.saptha.modal.UserDto;
import com.saptha.service.TaskService;
import com.saptha.service.UserServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController  {
    @Autowired

    private TaskService taskService;
    @Autowired
    private UserServices userServices;

    @PostMapping("/createTask")
    public ResponseEntity<Task> createTask(@RequestBody Task task,

                                           @RequestHeader("Authorization") String jwt) throws Exception {
        UserDto user=userServices.getUserProfle(jwt);
        Task createdTask=taskService.createTask(task,user.getRole());
        return  new ResponseEntity<>(createdTask, HttpStatus.CREATED);
    }
    @GetMapping("/{Id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id,
            @RequestHeader("Authorization") String jwt) throws Exception {
        UserDto user=userServices.getUserProfle(jwt);
        Task task=taskService.getTaskById(id);
        return  new ResponseEntity<>(task, HttpStatus.OK);
    }
    @GetMapping("/user")
    public ResponseEntity<List<Task>> getAssignedUserTask(@RequestParam(required = false) TaskStatus status,

                                           @RequestHeader("Authorization") String jwt) throws Exception {
        UserDto user=userServices.getUserProfle(jwt);
       List<Task>  task=taskService.assignedUsertask(user.getId(),status);
        return  new ResponseEntity<>(task, HttpStatus.OK);
    }
    @GetMapping()
    public ResponseEntity<List<Task>> getAllTask(@RequestParam(required = false) TaskStatus status,

                                                          @RequestHeader("Authorization") String jwt) throws Exception {
        UserDto user = userServices.getUserProfle(jwt);
        List<Task> task = taskService.getAllTask(status);
        return new ResponseEntity<>(task, HttpStatus.OK);
    }
    @PutMapping ("/{id}/user/{userid}/assigned")
    public ResponseEntity<Task> assigendTaskToUser(
            @PathVariable long id, @PathVariable Long userid,
             @RequestHeader("Authorization") String jwt) throws Exception {
        UserDto user = userServices.getUserProfle(jwt);
        Task task = taskService.assingnedToUser(userid,id);
        return new ResponseEntity<>(task, HttpStatus.OK );
    }
    @PutMapping ("/{id}")
    public ResponseEntity<Task> updateTask(
            @PathVariable long id, @RequestBody Task req,
            @RequestHeader("Authorization") String jwt) throws Exception {
        UserDto user = userServices.getUserProfle(jwt);
        Task task = taskService.updateTask(id,req,user.getId());
        return new ResponseEntity<>(task, HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletetask(
            @PathVariable long id) throws Exception {

                    taskService.deleteTask(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/{id}/complete")
    public ResponseEntity<Task> completeTask(@PathVariable Long id) throws  Exception{
        Task tasks=taskService.completeTask(id);
        return  new ResponseEntity<>(tasks,HttpStatus.OK);
    }

}
