
package com.project.TaskFlow.service;

import java.util.List;

import com.project.TaskFlow.model.Task;

public interface TaskService {

	//creating the task
    Task createTaskData(Task task);
    
    //get all task
    List<Task> getAllTaskData();
    
    //get task by id
    Task getTaskData(Integer id);
    
    //delete task by id
    void deleteTaskData(Integer id);
    
    //update task
    Task updatetaskdata(Task t,Integer id );
}
