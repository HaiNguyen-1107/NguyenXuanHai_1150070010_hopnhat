package com.example.nguyenxuanhailab3_4_5;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.List;

public class CategoryActivity extends AppCompatActivity {

    private RecyclerView rvCategories;
    private CategoryAdapter adapter;
    private boolean allowRotate = false; // trạng thái bật/tắt xoay

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        // 1️⃣ Liên kết RecyclerView
        rvCategories = findViewById(R.id.rv_categories);
        rvCategories.setLayoutManager(new LinearLayoutManager(this));

        // 2️⃣ Liên kết nút "⚙️"
        Button btnSetting = findViewById(R.id.btn_setting);
        btnSetting.setOnClickListener(v -> {
            allowRotate = !allowRotate;

            if (allowRotate) {
                setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED);
                Toast.makeText(this, "Đã bật xoay ngang (ON)", Toast.LENGTH_SHORT).show();
            } else {
                setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
                Toast.makeText(this, "Đã tắt xoay ngang (OFF)", Toast.LENGTH_SHORT).show();
            }
        });

        // 3️⃣ Tạo danh sách chủ đề
        List<Category> categories = Arrays.asList(
                new Category("Truyện cười dân gian", R.drawable.ic_face),
                new Category("Truyện cười học đường", R.drawable.ic_face),
                new Category("Truyện cười gia đình", R.drawable.ic_face),
                new Category("Truyện cười công sở", R.drawable.ic_face),
                new Category("Truyện cười tình yêu", R.drawable.ic_face)
        );

        // 4️⃣ Gắn adapter hiển thị danh sách
        adapter = new CategoryAdapter(categories, category -> {
            Intent intent = new Intent(CategoryActivity.this, StoryListActivity.class);
            intent.putExtra("category_name", category.getName());
            startActivity(intent);
        });

        rvCategories.setAdapter(adapter);

        // Mặc định KHÔNG cho xoay ngang
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
    }
}
