package com.example.lab3th_nguyenxuanhai;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;

public class FoodAdapter extends ArrayAdapter<Food> {

    public FoodAdapter(Context context, List<Food> foodList) {
        super(context, 0, foodList);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // Lấy đối tượng dữ liệu cho vị trí này
        Food food = getItem(position);

        // Kiểm tra xem view đang được tái sử dụng, nếu không thì inflate view mới
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.custom_list_item, parent, false);
        }

        // Tham chiếu đến các View trong layout tùy chỉnh
        ImageView foodImage = convertView.findViewById(R.id.food_image);
        TextView foodName = convertView.findViewById(R.id.food_name);
        TextView foodDescription = convertView.findViewById(R.id.food_description);
        TextView foodPrice = convertView.findViewById(R.id.food_price);
        // ImageView editButton = convertView.findViewById(R.id.edit_button);
        // ImageView deleteButton = convertView.findViewById(R.id.delete_button);

        // Đổ dữ liệu vào các View
        if (food != null) {
            foodImage.setImageResource(food.getImageResId());
            foodName.setText(food.getName());
            foodDescription.setText(food.getDescription());
            foodPrice.setText(food.getPrice());

            // Gắn listener cho các nút nếu cần (theo yêu cầu thì chưa cần thực hiện chức năng)
            // editButton.setOnClickListener(...);
            // deleteButton.setOnClickListener(...);
        }

        return convertView;
    }
}