package com.example.documentmanagement.po;

import java.util.Date;

public class AuditFileUser {
    private ApplyFile applyFile;
    private String auditUser;
    private Date auditTime;

    public ApplyFile getApplyFile() {
        return applyFile;
    }

    public void setApplyFile(ApplyFile applyFile) {
        this.applyFile = applyFile;
    }

    public String getAuditUser() {
        return auditUser;
    }

    public void setAuditUser(String auditUser) {
        this.auditUser = auditUser;
    }

    public Date getAuditTime() {
        return auditTime;
    }

    public void setAuditTime(Date auditTime) {
        this.auditTime = auditTime;
    }

}
