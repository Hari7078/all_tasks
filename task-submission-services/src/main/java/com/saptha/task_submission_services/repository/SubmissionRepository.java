package com.saptha.task_submission_services.repository;

import com.saptha.task_submission_services.model.Submission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubmissionRepository extends JpaRepository<Submission,Long> {
List<Submission> findByTaskId(Long taskId);
}
