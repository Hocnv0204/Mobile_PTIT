package com.hocnv.mobile_0603;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class Ex3PickImageActivity extends AppCompatActivity {
    private ImageView imageView;

    private final ActivityResultLauncher<Intent> pickLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() != RESULT_OK || result.getData() == null) return;
                Uri uri = result.getData().getData();
                if (uri == null) return;
                imageView.setImageURI(uri);
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ex3_pick_image);

        imageView = findViewById(R.id.imageView);
        Button btnPick = findViewById(R.id.btnPick);

        btnPick.setOnClickListener(v -> {
            try {
                Intent i = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                i.setType("image/*");
                pickLauncher.launch(i);
            } catch (Exception e) {
                Toast.makeText(this, "Không thể mở bộ sưu tập ảnh", Toast.LENGTH_SHORT).show();
            }
        });
    }
}

