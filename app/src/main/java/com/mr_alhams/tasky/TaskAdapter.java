
package com.mr_alhams.tasky;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.mr_alhams.tasky.databinding.ItemTicketBinding;

import java.util.ArrayList;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private List<TaskyEntity> tasks;

    public TaskAdapter(List<TaskyEntity> tasks) {
        this.tasks = tasks != null ? tasks : new ArrayList<>();
    }

    public void setTasks(List<TaskyEntity> newTasks) {
        this.tasks = newTasks != null ? newTasks : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemTicketBinding binding = ItemTicketBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new TaskViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        TaskyEntity task = tasks.get(position);

        holder.binding.tvTitle.setText(task.getTitle());
        holder.binding.tvLocation.setText(task.getLocation());
        holder.binding.tvStatus.setText(task.getStatus());
        holder.binding.tvPriority.setText("Task #" + task.getId());

        if (task.getPhoto() != null) {
            holder.binding.ivTaskPhoto.setImageBitmap(task.getPhoto());
        } else {
            holder.binding.ivTaskPhoto.setImageResource(android.R.drawable.ic_menu_gallery);
        }
    }

    @Override
    public int getItemCount() {
        return tasks.size();
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {
        ItemTicketBinding binding;

        public TaskViewHolder(@NonNull ItemTicketBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}