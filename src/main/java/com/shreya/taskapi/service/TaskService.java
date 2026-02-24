package com.shreya.taskapi.service;

import com.shreya.taskapi.dto.TaskDTO;
import com.shreya.taskapi.entity.Task;
import com.shreya.taskapi.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {
    @Autowired
    private TaskRepository taskRepository;

    public TaskDTO creatTask(TaskDTO taskDTO){
        Task task = new Task();
        task.setId(taskDTO.getId());
        task.setTitle(taskDTO.getTitle());
        task.setDescription(taskDTO.getDescription());
        task.setStatus(taskDTO.getStatus());

        Task savedTask = taskRepository.save(task);

        return new TaskDTO(savedTask.getId(), savedTask.getTitle(),savedTask.getDescription(),savedTask.getStatus());
    }

    public List<TaskDTO> getAllTasks() {
        List<Task> tasks = taskRepository.findAll();
        return tasks.stream().map(task -> new TaskDTO(task.getId(), task.getTitle(), task.getDescription(), task.getStatus())).collect(Collectors.toList());
    }

    public TaskDTO getTaskById(Long id){
       Task task = taskRepository.findById(id).orElseThrow(() ->new RuntimeException("Not Found"));
       return new TaskDTO(task.getId(),task.getTitle(),task.getDescription(),task.getStatus());
    }

    public void deleteTaskById(Long id){
        if(!taskRepository.existsById(id)){
            throw new RuntimeException("Not found");
        }
        taskRepository.deleteById(id);
    }

    public TaskDTO updateTaskById(TaskDTO taskDTO,Long id) {

        Task task = taskRepository.findById(id).orElseThrow(()->new RuntimeException("not found"));

        task.setTitle(taskDTO.getTitle());
        task.setDescription(taskDTO.getDescription());
        task.setStatus(taskDTO.getStatus());

        Task updatedTask = taskRepository.save(task);

        return new TaskDTO(updatedTask.getId(),updatedTask.getTitle(),updatedTask.getDescription(),updatedTask.getStatus());
    }
}
