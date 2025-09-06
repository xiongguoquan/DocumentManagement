package com.example.documentmanagement.mapper;

import com.example.documentmanagement.po.ApplyFile;
import com.example.documentmanagement.po.ApplyId_FileId;
import com.example.documentmanagement.po.AuditFileUser;
import com.example.documentmanagement.po.AuditMess;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ApplyFileMapper {
    List<ApplyFile> findApplyFilesByStats(String stats);
    List<ApplyFile> findFileByApplyUser(String applyUser);
    ApplyFile findFileByApplyId(int applyId);
    int addApplyFile(ApplyFile applyFile);
    int updateApplyFile(ApplyFile applyFile);
    int deleteApplyFileByApplyId(int applyId);
    int deleteApplyFileByApplyUser(String applyUser);
    List<AuditFileUser> findAllAuditedFile(String stats);
    int addMessToAuditUserFile(AuditFileUser auditFileUser);
    AuditMess findAuditMess(int applyId);
    int findMaxFileId();
    int deleteAuditRecord(int applyId);
    int findApplyId_FileId(int applyId);
    int addApplyId_FileId(ApplyId_FileId applyId_fileId);
    int deleteApplyId_FileId(int applyId);
    List<Integer> findApplyFileByApplyUserAndStats(@Param("applyUser") String applyUser, @Param("stats") String stats);
}
