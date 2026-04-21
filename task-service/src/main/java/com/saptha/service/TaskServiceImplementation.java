package com.saptha.service;

import com.saptha.modal.Task;
import com.saptha.modal.TaskStatus;
import com.saptha.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskServiceImplementation implements TaskService{
    @Autowired
    private TaskRepository taskRepository;

    @Override
    public Task createTask(Task task, String requsterRole) throws Exception {
       if(!requsterRole.equals("ROLE_ADMIN")){
           throw new Exception(("only admin can create task"));
       }
        task.setStatus(TaskStatus.PENDING);
       task.setCreatedAt(LocalDateTime.now());
        return taskRepository.save(task);
    }

    @Override
    public Task getTaskById(Long id) throws Exception {
        return taskRepository.findById(id).orElseThrow(()->new Exception("task not found with id"+ id));
    }

    @Override
    public List<Task> getAllTask(TaskStatus status) {
        List<Task> allTask=taskRepository.findAll();
 List<Task> filteredTask=allTask.stream().filter(task -> status==null || task.getStatus().name().equalsIgnoreCase(status.toString()))
         .collect(Collectors.toList());
        return filteredTask ;
    }

    @Override
    public Task updateTask(Long id, Task updateTask, Long userId) throws Exception {

Task existingTask= getTaskById(id);
if(updateTask.getTitle()!=null){
    existingTask.setTitle(updateTask.getTitle());
}
if (updateTask.getDeadline()!=null){
    existingTask.setDeadline(updateTask.getDeadline());
}
if (updateTask.getStatus()!=null){

    existingTask.setStatus(updateTask.getStatus());
}


        return null;
    }

    @Override
    public void deleteTask(Long id) throws Exception {
        getTaskById(id);
        taskRepository.deleteById(id);


    }

    @Override
    public Task assingnedToUser(Long userId, Long taskId) throws Exception {

        Task task= getTaskById(taskId);
        task.setAssignedUserId(userId);
        task.setStatus(TaskStatus.DONE );

        return null;
    }

    @Override
    public List<Task> assignedUsertask(Long userId, TaskStatus status) {
List<Task> allTasks=taskRepository.findByAssignedUserId(userId);
List<Task> filteredTask=allTasks.stream().filter(task -> status==null || task.getStatus().name().equalsIgnoreCase(status.toString())).collect(Collectors.toList());


    return filteredTask;

    }

    @Override
    public Task completeTask(Long taskId) throws Exception {
        Task task=getTaskById(taskId);
        task.setStatus(TaskStatus.DONE);
        return taskRepository.save(task);
    }
}
