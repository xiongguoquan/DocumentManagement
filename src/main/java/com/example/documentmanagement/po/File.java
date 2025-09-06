package com.example.documentmanagement.po;



import java.util.Date;

public class File {
    private int fileId;
    private String fileName;
    private String userName;
    private int fileSize;
    private String text;
    private Date createTime;
    private Date corrTime;

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    // Getters and Setters
    public int getFileId() {
        return fileId;
    }

    public void setFileId(int fileId) {
        this.fileId = fileId;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public int getFileSize() {
        return fileSize;
    }

    public void setFileSize(int fileSize) {
        this.fileSize = fileSize;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getCorrTime() {
        return corrTime;
    }

    public void setCorrTime(Date corrTime) {
        this.corrTime = corrTime;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    @Override
    public String toString() {
        return "File{" +
                "fileId=" + fileId +
                ", fileName='" + fileName + '\'' +
                ", userName='" + userName + '\'' +
                ", fileSize=" + fileSize +
                ", text='" + text + '\'' +
                ", createTime=" + createTime +
                ", corrTime=" + corrTime +
                '}';
    }
}