package com.mr_alhams.tasky;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.mr_alhams.tasky.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;
    TaskyViewModel taskyViewModel;
    TaskAdapter adapter;

    List<TaskyEntity> allTasks = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        adapter = new TaskAdapter(allTasks);

        binding.recyclerViewTasks.setLayoutManager(new LinearLayoutManager(this));

        binding.recyclerViewTasks.setAdapter(adapter);

        taskyViewModel = new ViewModelProvider(this).get(TaskyViewModel.class);
        taskyViewModel.getAllTasks().observe(this, tasks -> {
            allTasks = tasks != null ? tasks : new ArrayList<>();
            adapter.setTasks(allTasks);
            binding.tvEmptyState.setVisibility(allTasks.isEmpty() ? View.VISIBLE : View.GONE);
        });

        binding.fabAddTask.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, activity_add_task.class);
                startActivity(intent);
            }
        });
    }
}