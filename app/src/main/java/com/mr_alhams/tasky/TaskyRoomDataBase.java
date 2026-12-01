package com.mr_alhams.tasky;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.sqlite.db.SupportSQLiteOpenHelper;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {TaskyEntity.class}, version = 1)
@TypeConverters({Converter.class})

public abstract class TaskyRoomDataBase extends RoomDatabase {

    public abstract TaskyDao taskyDao();

    private static volatile TaskyRoomDataBase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;
    static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    static TaskyRoomDataBase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (TaskyRoomDataBase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    TaskyRoomDataBase.class, "word_database")
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}