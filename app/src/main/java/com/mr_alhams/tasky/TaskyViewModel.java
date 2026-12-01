package com.mr_alhams.tasky;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

public class TaskyViewModel extends AndroidViewModel {

    private final TaskyRepository repository;


    public TaskyViewModel(@NonNull Application application) {
        super(application);
        repository = new TaskyRepository(application);

    }

    public LiveData<List<TaskyEntity>> getAllTasks() {
        return repository.getAllTasks();
    }

    public LiveData<TaskyEntity> getTaskById(int id) {
        return repository.getTaskById(id);
    }

    public void insertTasky(TaskyEntity task) {
        repository.insertTasky(task);
    }

    public void updateTasky(TaskyEntity task) {
        repository.updateTasky(task);
    }

    public void deleteTasky(TaskyEntity task) {
        repository.deleteTasky(task);
    }
}