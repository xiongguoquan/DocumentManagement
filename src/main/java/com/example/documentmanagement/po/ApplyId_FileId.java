package com.example.documentmanagement.po;

public class ApplyId_FileId {
    private int applyId;
    private int fileId;
public ApplyId_FileId(){}
    public ApplyId_FileId(int applyId, int fileId) {
        this.applyId = applyId;
        this.fileId = fileId;
    }

    public int getApplyId() {
        return applyId;
    }

    public void setApplyId(int applyId) {
        this.applyId = applyId;
    }

    public int getFileId() {
        return fileId;
    }

    public void setFileId(int fileId) {
        this.fileId = fileId;
    }
}
