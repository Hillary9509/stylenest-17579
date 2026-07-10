package com.example.stylenest.models;

public class Category {
    private final String name;
    private int iconRes;
    private String imageUrl;

    public Category(String name, int iconRes) {
        this.name = name;
        this.iconRes = iconRes;
    }

    public Category(String name, String imageUrl) {
        this.name = name;
        this.imageUrl = imageUrl;
    }

    public String getName() { return name; }
    public int getIconRes() { return iconRes; }
    public String getImageUrl() { return imageUrl; }
}