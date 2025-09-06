package com.example.documentmanagement.po;

import java.util.Date;

public class RecycleFile {
    private int recycleId;
    private String loginName;
    private File file;
    private Date recycleTime;

    // Getters and Setters
    public int getRecycleId() {
        return recycleId;
    }

    public void setRecycleId(int recycleId) {
        this.recycleId = recycleId;
    }

    public String getLoginName() {
        return loginName;
    }

    public void setLoginName(String loginName) {
        this.loginName = loginName;
    }

    public File getFile() {
        return file;
    }

    public void setFile(File file) {
        this.file = file;
    }

    public Date getRecycleTime() {
        return recycleTime;
    }

    public void setRecycleTime(Date recycleTime) {
        this.recycleTime = recycleTime;
    }

    @Override
    public String toString() {
        return "RecycleFile{" +
                "recycleId=" + recycleId +
                ", loginName='" + loginName + '\'' +
                ", file=" + file +
                ", recycleTime=" + recycleTime +
                '}';
    }
}