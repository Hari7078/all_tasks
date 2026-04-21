package com.saptha.task_submission_services.service;

import com.saptha.task_submission_services.model.Submission;

import java.util.List;

public interface SubmissionService {
    Submission submitTask (Long taskId, String githubLink,Long userId, String jwt ) throws  Exception;
    Submission getTaskSubmmissionBYId (Long submissionId) throws  Exception;
    List<Submission> getAllTaskSubmission();

  List<Submission> getTaskSubmissionByTaskId(Long taskId);
  Submission acceptDeclineSubmission(Long id, String status) throws  Exception;



}
