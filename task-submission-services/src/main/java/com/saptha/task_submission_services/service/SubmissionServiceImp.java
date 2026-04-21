package com.saptha.task_submission_services.service;

import com.saptha.task_submission_services.model.Submission;
import com.saptha.task_submission_services.model.TaskDto;
import com.saptha.task_submission_services.repository.SubmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service
public class SubmissionServiceImp implements SubmissionService{
@Autowired
    private SubmissionRepository submissionRepository;
@Autowired
private  TaskService taskService;

    @Override
    public Submission submitTask(Long taskId, String githubLink, Long userId,String jwt) throws Exception {
        TaskDto task = taskService.getTaskById(taskId, jwt);
        Submission submission = null;
        if (task != null) {
            submission = new Submission();
            submission.setTaskId(taskId);
            submission.setUserId(userId);
            submission.setSubmissionTime(LocalDateTime.now());
            submission.setGithubLink(githubLink);
            return submissionRepository.save(submission);
        }
       throw  new Exception("Task not found with id :"+ taskId);
    }

    @Override
    public Submission getTaskSubmmissionBYId(Long submissionid) throws Exception {

        return submissionRepository.findById(submissionid).orElseThrow(()->new Exception("Task Submission not found with id"+ submissionid));
    }

    @Override
    public List<Submission> getAllTaskSubmission() {
        return submissionRepository.findAll();
    }

    @Override
    public List<Submission> getTaskSubmissionByTaskId(Long taskId) {
        return submissionRepository.findByTaskId(taskId);
    }


    @Override
    public  Submission acceptDeclineSubmission(Long id, String status) throws Exception {

      Submission submission=getTaskSubmmissionBYId(id);
      submission.setStatus(status);
      if (status.equals("ACCEPT")) {
          taskService.completeTask(submission.getTaskId());
      }
        return submissionRepository.save(submission);
    }

}
