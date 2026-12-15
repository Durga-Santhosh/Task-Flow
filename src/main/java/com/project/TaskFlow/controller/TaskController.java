package com.project.TaskFlow.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.TaskFlow.model.Task;
import com.project.TaskFlow.service.TaskService;

@CrossOrigin(
	    origins = "https://task-flow-frontend-iota-nine.vercel.app",
	    allowedHeaders = "*",
	    methods = {
	        org.springframework.web.bind.annotation.RequestMethod.GET,
	        org.springframework.web.bind.annotation.RequestMethod.POST,
	        org.springframework.web.bind.annotation.RequestMethod.PUT,
	        org.springframework.web.bind.annotation.RequestMethod.DELETE,
	        org.springframework.web.bind.annotation.RequestMethod.OPTIONS
	    }
	)
@RestController
@RequestMapping("/api")
public class TaskController {

	@Autowired
	TaskService taskService;

	@GetMapping("/welcome")
	String display() {
		return "welcome to Task Flow Application";
	}

	// http:localhost:7103/api/createtask
	@PostMapping("/createtask")
	Task createTask(@RequestBody Task task) {
		return taskService.createTaskData(task);
	}

	// http://localhost:7103/api/tasks
	@GetMapping("/tasks")
	List<Task> getAllTask() {
		return taskService.getAllTaskData();
	}

	// http://localhost:7103/api/tasks/2
	@GetMapping("/tasks/{id}")
	Task getTaskById(@PathVariable Integer id) {
		return taskService.getTaskData(id);
	}
	
	// http://localhost:7103/api/delete/2
	@DeleteMapping("/delete/{id}")
	String deleteTask(@PathVariable Integer id) {
		taskService.deleteTaskData(id);
		return("Task"+id+"Delete sucessfuly");
	}
	
	// http://localhost:7103/api/update/5
	@PutMapping("/update/{id}")
	Task updateTask(@RequestBody Task t,@PathVariable Integer id) {
		return taskService.updatetaskdata(t, id);
	}
	

}
