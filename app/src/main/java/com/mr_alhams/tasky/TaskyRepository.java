package com.mr_alhams.tasky;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;

public class TaskyRepository {

    private final TaskyDao taskyDao;


    public TaskyRepository(Application application) {
        TaskyRoomDataBase db = TaskyRoomDataBase.getDatabase(application);
        taskyDao = db.taskyDao();

    }

     LiveData<List<TaskyEntity>> getAllTasks() {
        return taskyDao.getAllTask();
    }

     LiveData<TaskyEntity> getTaskById(int id) {
        return taskyDao.getTasksByTaskId(id);
    }

     void insertTasky(TaskyEntity task) {
        TaskyRoomDataBase.databaseWriteExecutor.execute(()
                -> taskyDao.insertTasky(task));
    }

     void updateTasky(TaskyEntity task) {
        TaskyRoomDataBase.databaseWriteExecutor.execute(()
                -> taskyDao.updateTasky(task));
    }

     void deleteTasky(TaskyEntity task) {
        TaskyRoomDataBase.databaseWriteExecutor.execute(()
                -> taskyDao.deleteTasky(task));
    }
}