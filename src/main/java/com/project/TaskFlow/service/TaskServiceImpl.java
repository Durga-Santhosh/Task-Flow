package com.project.TaskFlow.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.TaskFlow.model.Task;
import com.project.TaskFlow.repo.TaskRepo;

@Service
public class TaskServiceImpl implements TaskService {

	@Autowired
	TaskRepo taskRepo;

	@Override
	public Task createTaskData(Task t) {
		return taskRepo.save(t);
	}

	@Override
	public List<Task> getAllTaskData() {
		return taskRepo.findAll();
	}

	@Override
	public Task getTaskData(Integer id) {
		return taskRepo.findById(id).get();
	}

	@Override
	public void deleteTaskData(Integer id) {
		taskRepo.deleteById(id);
	}

	@Override
	public Task updatetaskdata(Task t, Integer id) {
		
		Task taskUpdate=getTaskData(id);
		taskUpdate.setTitle(t.getTitle());
		taskUpdate.setDescription(t.getDescription());
		taskUpdate.setPriority(t.getPriority());
		taskUpdate.setStatus(t.getStatus());
		taskUpdate.setUpdateAt(t.getUpdateAt());
		
		return taskRepo.save(taskUpdate);
	}

}
