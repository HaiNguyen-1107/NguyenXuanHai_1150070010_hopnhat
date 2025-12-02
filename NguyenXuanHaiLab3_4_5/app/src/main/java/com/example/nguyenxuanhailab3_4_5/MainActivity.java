package com.example.nguyenxuanhailab3_4_5;

import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.widget.Switch;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Switch switchRotate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        switchRotate = findViewById(R.id.switchRotate);

        // Mặc định: KHÔNG cho xoay (Portrait)
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        // Khi người dùng bật/tắt Switch
        switchRotate.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                // Cho phép xoay ngang
                setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED);
            } else {
                // Khóa xoay ngang
                setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
            }
        });
    }
}
