package com.hocnv.mobile_0603;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class Ex4CameraActivity extends AppCompatActivity {
    private ImageView imageView;

    private final ActivityResultLauncher<Intent> cameraLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() != RESULT_OK || result.getData() == null) return;
                Object extra = result.getData().getExtras() == null ? null : result.getData().getExtras().get("data");
                if (extra instanceof Bitmap) {
                    imageView.setImageBitmap((Bitmap) extra);
                } else {
                    Toast.makeText(this, "Không lấy được ảnh (thiết bị trả về null)", Toast.LENGTH_SHORT).show();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ex4_camera);

        imageView = findViewById(R.id.imageView);
        Button btnCapture = findViewById(R.id.btnCapture);

        btnCapture.setOnClickListener(v -> {
            try {
                Intent i = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                cameraLauncher.launch(i);
            } catch (Exception e) {
                Toast.makeText(this, "Không thể mở camera", Toast.LENGTH_SHORT).show();
            }
        });
    }
}

