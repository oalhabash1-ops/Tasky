package com.mr_alhams.tasky;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;



@Dao

public interface TaskyDao {

    @Insert
    void insertTasky(TaskyEntity task);


    @Update
    void updateTasky(TaskyEntity task);

    @Delete
    void deleteTasky(TaskyEntity task);

    @Query("SELECT * FROM Taskyentity")
    LiveData<List<TaskyEntity>> getAllTask ();

    @Query("SELECT * FROM Taskyentity WHERE id = :id")
    LiveData<TaskyEntity> getTasksByTaskId (int id);


}
