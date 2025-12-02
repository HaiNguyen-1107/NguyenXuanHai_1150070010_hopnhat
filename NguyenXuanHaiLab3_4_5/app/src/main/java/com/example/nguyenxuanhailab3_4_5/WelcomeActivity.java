package com.example.nguyenxuanhailab3_4_5;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        // Tự động chuyển sau 3 giây
        new Handler().postDelayed(() -> {
            Intent intent = new Intent(WelcomeActivity.this, CategoryActivity.class);
            startActivity(intent);
            finish();
        }, 3000); // 3000 milliseconds = 3 giây
    }
}