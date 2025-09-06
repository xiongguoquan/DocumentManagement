package com.example.documentmanagement.po;

import java.util.Date;

public class DownloadFile {
    private int downLoadId;
    private User user;
    private File file;
    private Date downLoadTime;

    // Getters and Setters
    public int getDownLoadId() {
        return downLoadId;
    }

    public void setDownLoadId(int downLoadId) {
        this.downLoadId = downLoadId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public File getFile() {
        return file;
    }

    public void setFile(File file) {
        this.file = file;
    }

    public Date getDownLoadTime() {
        return downLoadTime;
    }

    public void setDownLoadTime(Date downLoadTime) {
        this.downLoadTime = downLoadTime;
    }

    @Override
    public String toString() {
        return "DownloadFile{" +
                "downLoadId=" + downLoadId +
                ", user=" + user +
                ", file=" + file +
                ", downLoadTime=" + downLoadTime +
                '}';
    }
}