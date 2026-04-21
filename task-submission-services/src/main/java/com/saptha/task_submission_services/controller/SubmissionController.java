package com.saptha.task_submission_services.controller;

import com.saptha.task_submission_services.model.Submission;
import com.saptha.task_submission_services.model.UserDto;
import com.saptha.task_submission_services.service.SubmissionService;
import com.saptha.task_submission_services.service.TaskService;
import com.saptha.task_submission_services.service.Userservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class SubmissionController {
    @Autowired
    private SubmissionService submissionService;
    @Autowired
    private Userservice userservice;
    @Autowired
    private TaskService taskService;

    @PostMapping()
    public ResponseEntity<Submission> submiteTask(@RequestParam Long task_id, @RequestParam String github_link, @RequestHeader("Authorization") String jwt) throws Exception {
        UserDto user = userservice.getUserProfile(jwt);
        Submission submission = submissionService.submitTask(task_id, github_link, user.getId(), jwt);
        return new ResponseEntity<>(submission, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Submission> getSubmissionBYId(@PathVariable Long id,
                                                        @RequestHeader("Authorization") String jwt) throws Exception {
        UserDto user = userservice.getUserProfile(jwt);
        Submission submission = (Submission) submissionService.getTaskSubmmissionBYId(id);
        return new ResponseEntity<>(submission, HttpStatus.CREATED);
    }

    @GetMapping()
    public ResponseEntity<List<Submission>> getAllSubmissios(
            @RequestHeader("Authorization") String jwt) throws Exception {
        UserDto user = userservice.getUserProfile(jwt);
        List<Submission> submissions = submissionService.getAllTaskSubmission();
        return new ResponseEntity<>(submissions, HttpStatus.CREATED);
    }

    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<Submission>> getAllSubmissios(@PathVariable Long taskId,
                                                             @RequestHeader("Authorization") String jwt) throws Exception {
        UserDto user = userservice.getUserProfile(jwt);
        List<Submission> submissions = submissionService.getTaskSubmissionByTaskId(taskId); // Note the plural
        return new ResponseEntity<>(submissions, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Submission>  acceptDeclineSubmission(@PathVariable Long id,@RequestParam ("Status")String status,
                                                             @RequestHeader("Authorization") String jwt) throws Exception {
        UserDto user = userservice.getUserProfile(jwt);
       Submission submission = submissionService.acceptDeclineSubmission(id,status); // Note the plural
        return new ResponseEntity<>(submission, HttpStatus.CREATED);
    }
}