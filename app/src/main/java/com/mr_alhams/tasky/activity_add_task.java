package com.mr_alhams.tasky;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.mr_alhams.tasky.databinding.ActivityAddTaskBinding;

import java.io.IOException;

public class activity_add_task extends AppCompatActivity {

    ActivityAddTaskBinding binding;
    TaskyViewModel taskyViewModel;
    Bitmap photo;

    ActivityResultLauncher<Intent> cameraLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Bundle extras = result.getData().getExtras();
                        if (extras != null) {
                            Bitmap bitmap = (Bitmap) extras.get("data");
                            if (bitmap != null) {
                                photo = bitmap;
                                binding.ivSelectedPhoto.setImageBitmap(bitmap);
                                binding.tvPhotoSubtitle.setText("Photo selected");
                            }
                        }
                    }
                }
            }
    );

    ActivityResultLauncher<Intent> galleryLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Uri selectedUri = result.getData().getData();
                        if (selectedUri != null) {
                            try {
                                Bitmap bmp = MediaStore.Images.Media.getBitmap(getContentResolver(), selectedUri);
                                photo = bmp;
                                binding.ivSelectedPhoto.setImageBitmap(bmp);
                                binding.tvPhotoSubtitle.setText("Photo selected");
                            } catch (IOException e) {
                                e.printStackTrace();
                                Toast.makeText(activity_add_task.this, "Could not load image", Toast.LENGTH_SHORT).show();
                            }
                        }
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddTaskBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        taskyViewModel = new ViewModelProvider(this).get(TaskyViewModel.class);

        binding.btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        View.OnClickListener pickPhotoClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showImagePickerDialog();
            }
        };

        binding.cardPickPhoto.setOnClickListener(pickPhotoClickListener);
        binding.btnSelectPhoto.setOnClickListener(pickPhotoClickListener);

        binding.btnSaveTask.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = binding.etTaskTitle.getText().toString().trim();
                String location = binding.etTaskLocation.getText().toString().trim();

                if (title.isEmpty()) {
                    binding.etTaskTitle.setError("Please enter task title");
                    return;
                }
                if (location.isEmpty()) {
                    binding.etTaskLocation.setError("Please enter location");
                    return;
                }

                String status = "Pending";
                int checkedId = binding.rgStatus.getCheckedRadioButtonId();
                if (checkedId == R.id.rbInProgress) {
                    status = "In Progress";
                } else if (checkedId == R.id.rbCompleted) {
                    status = "Completed";
                }

                TaskyEntity newTask = new TaskyEntity(title, location, status, photo);
                taskyViewModel.insertTasky(newTask);

                Toast.makeText(activity_add_task.this, "Task added successfully", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }

    private void showImagePickerDialog() {
        AlertDialog.Builder dialog = new AlertDialog.Builder(activity_add_task.this);
        dialog.setTitle("Choose Image");

        dialog.setPositiveButton("Camera", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                cameraLauncher.launch(cameraIntent);
            }
        });

        dialog.setNegativeButton("Gallery", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Intent galleryIntent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                galleryLauncher.launch(galleryIntent);
            }
        });

        dialog.setNeutralButton("Cancel", null);
        dialog.show();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("saved_title", binding.etTaskTitle.getText().toString());
        outState.putString("saved_location", binding.etTaskLocation.getText().toString());
        outState.putInt("saved_status_id", binding.rgStatus.getCheckedRadioButtonId());
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        binding.etTaskTitle.setText(savedInstanceState.getString("saved_title"));
        binding.etTaskLocation.setText(savedInstanceState.getString("saved_location"));
        int savedStatusId = savedInstanceState.getInt("saved_status_id", R.id.rbPending);
        binding.rgStatus.check(savedStatusId);
    }
}