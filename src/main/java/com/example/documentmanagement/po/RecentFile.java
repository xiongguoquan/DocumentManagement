package com.example.documentmanagement.po;

public class RecentFile {
    private int recentId;
    private String loginName;
    private File file;

    public RecentFile(String loginName,File file) {
        this.loginName = loginName;
        this.file=file;
    }
    public RecentFile(){};
    // Getters and Setters
    public int getRecentId() {
        return recentId;
    }

    public void setRecentId(int recentId) {
        this.recentId = recentId;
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

    @Override
    public String toString() {
        return "RecentFile{" +
                "recentId=" + recentId +
                ", loginName=" + loginName +
                ", file=" + file +
                '}';
    }
}