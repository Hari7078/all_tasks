package com.saptha.service;

import com.saptha.modal.Task;
import com.saptha.modal.TaskStatus;

import java.util.List;

public interface TaskService {
    Task createTask(Task task , String requsterRole) throws  Exception;
Task getTaskById(Long id) throws  Exception;
List<Task> getAllTask (TaskStatus status);
Task updateTask(Long id , Task updateTask, Long userId) throws  Exception;
void  deleteTask (Long id) throws Exception;
Task assingnedToUser(Long userId, Long taskId) throws Exception;
List<Task> assignedUsertask(Long userId, TaskStatus status) ;
Task completeTask(Long taskId) throws  Exception;


}
