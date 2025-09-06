package com.example.documentmanagement.service.serviceImpl;

import com.example.documentmanagement.mapper.RecentFileMapper;
import com.example.documentmanagement.po.RecentFile;
import com.example.documentmanagement.service.RecentFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
@Transactional
public class RecentFileServiceImpl implements RecentFileService {
    @Autowired
    private RecentFileMapper recentFileMapper;

    @Override
    public List<RecentFile> findAllRecentFiles() {
        return manageDocuments();
    }

    @Override
    public int addRecentFile(RecentFile recentFile) {
        return recentFileMapper.addRecentFile(recentFile);
    }

    @Override
    public int deleteRecentFile(int recentId) {
        return recentFileMapper.deleteRecentFile(recentId);
    }
    @Override
    public int deleteRecentFileByLoginName(String loginName){
        return recentFileMapper.deleteRecentFileByLoginName(loginName);
    }

/*    public void manageDocuments() {
        ZonedDateTime now = ZonedDateTime.now(ZoneId.systemDefault());
        ZonedDateTime sevenDaysAgo = now.minusDays(7);

        List<RecentFile> allDocuments = recentFileMapper.findAllRecentFiles();
        List<RecentFile> recentFilesWithinSevenDays = new ArrayList<>();

        for (RecentFile document : allDocuments) {
            ZonedDateTime documentCreateTime = document.getFile().getCreateTime().toInstant().atZone(ZoneId.systemDefault());
            if (documentCreateTime.isAfter(sevenDaysAgo) || documentCreateTime.isEqual(sevenDaysAgo)) {
                recentFilesWithinSevenDays.add(document);
                recentFileMapper.addRecentFile(document); // 将七天之内的文档添加回数据库
            } else {
                recentFileMapper.deleteRecentFile(document.getRecentId()); // 删除超过七天的文档
            }
        }
    }*/
public List<RecentFile> manageDocuments() {
    Date now = new Date(); // 获取当前时间
    long sevenDaysInMillis = 7L * 24 * 60 * 60 * 1000; // 七天的毫秒数
    Date sevenDaysAgo = new Date(now.getTime() - sevenDaysInMillis); // 七天前的时间

    List<RecentFile> allDocuments = recentFileMapper.findAllRecentFiles();
    List<RecentFile> recentFilesWithinSevenDays = new ArrayList<>();

    for (RecentFile document : allDocuments) {
        Date documentCreateTime = document.getFile().getCreateTime();
        if (documentCreateTime.after(sevenDaysAgo) || documentCreateTime.equals(sevenDaysAgo)) {
            recentFilesWithinSevenDays.add(document);
            //recentFileMapper.addRecentFile(document); // 将七天之内的文档添加回数据库
        }
        else {
            //recentFileMapper.deleteRecentFile(document.getRecentId()); // 删除超过七天的文档
        }
    }
    return recentFilesWithinSevenDays;
}
}