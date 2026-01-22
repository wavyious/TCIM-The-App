package com.example.tcim_theapp;

public class CommissionItem {
    private String title;
    private int imageResId;
    private Class<?> activityClass;
    private int backgroundResId;

    public CommissionItem(String title, int imageResId, Class<?> activityClass,int backgroundResId) {
        this.title = title;
        this.imageResId = imageResId;
        this.activityClass = activityClass;
        this.backgroundResId = backgroundResId;
    }

    public String getTitle() {
        return title;
    }

    public int getImageResId() {
        return imageResId;
    }
    public int getBackgroundResId() {
        return backgroundResId;
    }

    public Class<?> getActivityClass() {
        return activityClass;
    }
}
