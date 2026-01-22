package com.example.tcim_theapp;

public class CommissionModel {
    private String title;
    private int imageResId;
    private Class<?> activityClass;



    public CommissionModel(String title, int imageResId, Class<?> activityClass) {
        this.title = title;
        this.imageResId = imageResId;
        this.activityClass = activityClass;

    }

    public String getTitle() { return title; }
    public int getImageResId() { return imageResId; }
    public Class<?> getActivityClass() { return activityClass; }

}
