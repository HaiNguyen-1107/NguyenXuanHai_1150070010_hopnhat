package com.example.nguyenxuanhailab3_4_5;

import java.io.Serializable;

public class Story implements Serializable { // THÊM implements Serializable
    private String title;
    private String content;
    private String category;

    public Story(String title, String content, String category) {
        this.title = title;
        this.content = content;
        this.category = category;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public String getCategory() {
        return category;
    }
}