package com.example.documentmanagement.po;

public class UserId_FileId {
    int userId;
    int fileId;

    public UserId_FileId(int userId, int fileId) {
        this.userId = userId;
        this.fileId = fileId;
    }
    public UserId_FileId(){}
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getFileId() {
        return fileId;
    }

    public void setFileId(int fileId) {
        this.fileId = fileId;
    }
}
