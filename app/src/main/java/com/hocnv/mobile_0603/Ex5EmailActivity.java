package com.hocnv.mobile_0603;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class Ex5EmailActivity extends AppCompatActivity {
    private Uri attachmentUri;
    private TextView tvAttachment;

    private final ActivityResultLauncher<Intent> pickFileLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() != RESULT_OK || result.getData() == null) return;
                Uri uri = result.getData().getData();
                if (uri == null) return;
                attachmentUri = uri;
                tvAttachment.setText("Đính kèm: " + uri.toString());
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ex5_email);

        EditText edtTo = findViewById(R.id.edtTo);
        EditText edtSubject = findViewById(R.id.edtSubject);
        EditText edtBody = findViewById(R.id.edtBody);
        Button btnPick = findViewById(R.id.btnPickAttachment);
        Button btnSend = findViewById(R.id.btnSend);
        tvAttachment = findViewById(R.id.tvAttachment);

        btnPick.setOnClickListener(v -> {
            Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            i.addCategory(Intent.CATEGORY_OPENABLE);
            i.setType("*/*");
            pickFileLauncher.launch(i);
        });

        btnSend.setOnClickListener(v -> {
            String to = edtTo.getText().toString().trim();
            String subject = edtSubject.getText().toString();
            String body = edtBody.getText().toString();

            if (TextUtils.isEmpty(to)) {
                Toast.makeText(this, "Vui lòng nhập email người nhận", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent send = new Intent(Intent.ACTION_SEND);
            send.putExtra(Intent.EXTRA_EMAIL, new String[]{to});
            send.putExtra(Intent.EXTRA_SUBJECT, subject);
            send.putExtra(Intent.EXTRA_TEXT, body);

            if (attachmentUri != null) {
                send.putExtra(Intent.EXTRA_STREAM, attachmentUri);
                String mime = getContentResolver().getType(attachmentUri);
                send.setType(mime != null ? mime : "*/*");
                send.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                send.setClipData(ClipData.newUri(getContentResolver(), "attachment", attachmentUri));
            } else {
                send.setType("text/plain");
            }

            // Ưu tiên mở Gmail
            send.setPackage("com.google.android.gm");
            try {
                startActivity(send);
            } catch (Exception e) {
                // Gmail chưa cài đặt → hiển thị chooser
                send.setPackage(null);
                try {
                    startActivity(Intent.createChooser(send, "Chọn ứng dụng Email"));
                } catch (Exception ex) {
                    Toast.makeText(this, "Không có ứng dụng phù hợp để gửi email", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}

