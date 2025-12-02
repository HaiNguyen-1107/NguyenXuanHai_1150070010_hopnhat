package com.example.lab3th_nguyenxuanhai;

import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class FoodListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Đảm bảo bạn đặt màu Primary Color trong themes.xml là màu đậm như trong hình
        setContentView(R.layout.activity_food_list);

        ListView listView = findViewById(R.id.food_listview);

        // 1. Chuẩn bị Dữ liệu mẫu (Sử dụng tên hình ảnh Placeholder)
        // LƯU Ý: Bạn cần thêm các hình ảnh thực tế (hoặc placeholder) vào res/drawable
        // Ví dụ: R.drawable.hamburger, R.drawable.banh_mi, R.drawable.banh_bao,...
        List<Food> foodList = new ArrayList<>();
        foodList.add(new Food(R.drawable.img_hamburger, "Hamburger", "Bánh mì kẹp thịt bò", "Giá: 12.000đ"));
        foodList.add(new Food(R.drawable.img_banh_mi, "Bánh mì", "Bánh mì kẹp thịt", "Giá: 10.000đ"));
        foodList.add(new Food(R.drawable.img_banh_bao, "Bánh bao", "Bánh bao nhân thịt, trứng", "Giá: 12.000đ"));
        foodList.add(new Food(R.drawable.img_banh_u, "Bánh ú", "Bánh ú dùng cho tết, lễ", "Giá: 5.000đ"));
        foodList.add(new Food(R.drawable.img_banh_gio_chay, "Bánh giò chay", "Bánh giò chay bằng nếp hoặc tẻ", "Giá: 4.000đ"));
        foodList.add(new Food(R.drawable.img_banh_gio_thit, "Bánh giò nhân thịt", "Bánh giò nếp, tẻ có nhân thịt", "Giá: 6.000đ"));

        // 2. Thiết lập Adapter
        FoodAdapter adapter = new FoodAdapter(this, foodList);

        // 3. Gán Adapter cho ListView
        listView.setAdapter(adapter);

        // Yêu cầu: Menu chưa cần thực hiện chức năng.
        // Nếu bạn muốn hiển thị menu như hình (Thêm mới, Thoát), bạn có thể dùng PopupMenu
        // gắn vào ImageView overflow_menu.
    }
}