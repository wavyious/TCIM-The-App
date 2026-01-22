package com.example.tcim_theapp;


public class EventMedia {
    private String description;
    private int imageResId;

    public EventMedia(String description, int imageResId) {
        this.description = description;
        this.imageResId = imageResId;
    }

    public String getDescription() {
        return description;
    }

    public int getImageResId() {
        return imageResId;
    }
}
