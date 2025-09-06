package com.example.documentmanagement.po;


import java.util.Date;

public class ApplyFile {
    private int applyId;
    private String fileName;
    private String applyUser;
    private int fileSize;
    private String text;
    private Date applyTime;
    private String stats;

    public int getApplyId() {
        return applyId;
    }

    public void setApplyId(int applyId) {
        this.applyId = applyId;
    }


    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getApplyUser() {
        return applyUser;
    }

    public void setApplyUser(String apply_user) {
        this.applyUser = apply_user;
    }

    public int getFileSize() {
        return fileSize;
    }

    public void setFileSize(int fileSize) {
        this.fileSize = fileSize;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public Date getApplyTime() {
        return applyTime;
    }

    public void setApplyTime(Date applyTime) {
        this.applyTime = applyTime;
    }

    public String getStats() {
        return stats;
    }

    public void setStats(String stats) {
        this.stats = stats;
    }

    @Override
    public String toString() {
        return "ApplyFile{" +
                "applyId=" + applyId +
                ", fileName='" + fileName + '\'' +
                ", applyUser='" + applyUser + '\'' +
                ", fileSize=" + fileSize +
                ", text='" + text + '\'' +
                ", applyTime=" + applyTime +
                ", stats='" + stats + '\'' +
                '}';
    }
}
