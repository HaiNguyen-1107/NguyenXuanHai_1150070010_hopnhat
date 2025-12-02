package com.example.lab3th_nguyenxuanhai;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class CustomButtonActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Thiết lập layout đã tạo ở Bước 3
        setContentView(R.layout.activity_custom_button);

        // Nếu bạn muốn thay đổi trạng thái vô hiệu hóa (disabled) bằng code,
        // bạn sẽ làm như sau (nhưng trong trường hợp này, ta đã đặt trong XML):
        // Button colorDisabledButton = findViewById(R.id.color_disabled_button);
        // colorDisabledButton.setEnabled(false);
    }
}