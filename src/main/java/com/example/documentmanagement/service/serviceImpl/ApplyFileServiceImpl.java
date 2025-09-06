package com.example.documentmanagement.service.serviceImpl;

import com.example.documentmanagement.mapper.ApplyFileMapper;
import com.example.documentmanagement.po.ApplyFile;
import com.example.documentmanagement.po.ApplyId_FileId;
import com.example.documentmanagement.po.AuditFileUser;
import com.example.documentmanagement.po.AuditMess;
import com.example.documentmanagement.service.ApplyFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
@Transactional
public class ApplyFileServiceImpl implements ApplyFileService {

    @Autowired
    ApplyFileMapper applyFileMapper;
    @Override
    public List<ApplyFile> findApplyFilesByStats(String stats) {
        return applyFileMapper.findApplyFilesByStats(stats);
    }

    @Override
    public List<ApplyFile> findFileByApplyUser(String applyUser) {
        return applyFileMapper.findFileByApplyUser(applyUser);
    }

    @Override
    public ApplyFile findFileByApplyId(int applyId) {
        return applyFileMapper.findFileByApplyId(applyId);
    }

    @Override
    public int addApplyFile(ApplyFile applyFile) {
        return applyFileMapper.addApplyFile(applyFile);
    }

    @Override
    public int updateApplyFile(ApplyFile applyFile) {
        return applyFileMapper.updateApplyFile(applyFile);
    }

    @Override
    public int deleteApplyFileByApplyId(int applyId) {
        return applyFileMapper.deleteApplyFileByApplyId(applyId);
    }

    @Override
    public int deleteApplyFileByApplyUser(String applyUser) {
        return applyFileMapper.deleteApplyFileByApplyUser(applyUser);
    }

    @Override
    public List<AuditFileUser> findAllAuditedFile(String stats) {
        return applyFileMapper.findAllAuditedFile(stats);
    }

    @Override
    public int addMessToAuditUserFile(AuditFileUser auditFileUser) {
        return applyFileMapper.addMessToAuditUserFile(auditFileUser);
    }

    @Override
    public AuditMess findAuditMess(int applyId) {
        return applyFileMapper.findAuditMess(applyId);
    }

    @Override
    public int deleteAuditRecord(int applyId) {
        return applyFileMapper.deleteAuditRecord(applyId);
    }

    @Override
    public int findMaxFileId() {
        return applyFileMapper.findMaxFileId();
    }

    @Override
    public int findApplyId_FileId(int applyId) {
        return applyFileMapper.findApplyId_FileId(applyId);
    }

    @Override
    public int addApplyId_FileId(ApplyId_FileId applyId_fileId) {
        return applyFileMapper.addApplyId_FileId(applyId_fileId);
    }

    @Override
    public int deleteApplyId_FileId(int applyId) {
        return applyFileMapper.deleteApplyId_FileId(applyId);
    }

    @Override
    public List<Integer> findApplyFileByApplyUserAndStats(String applyUser, String stats) {
        return applyFileMapper.findApplyFileByApplyUserAndStats(applyUser,stats);
    }
}
