package com.example.lab3th_nguyenxuanhai;

public class Food {
    private int imageResId; // ID tài nguyên hình ảnh
    private String name;
    private String description;
    private String price;

    public Food(int imageResId, String name, String description, String price) {
        this.imageResId = imageResId;
        this.name = name;
        this.description = description;
        this.price = price;
    }

    // Getter methods
    public int getImageResId() { return imageResId; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getPrice() { return price; }
}