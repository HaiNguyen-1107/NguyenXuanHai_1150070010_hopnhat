package com.example.nguyenxuanhailab3_4_5;

public class Category {
    private String name;
    private int iconResId;

    public Category(String name, int iconResId) { // SỬA CONSTRUCTOR
        this.name = name;
        this.iconResId = iconResId;
    }

    public String getName() {
        return name;
    }

    public int getIconResId() { // THÊM GETTER
        return iconResId;
    }
}