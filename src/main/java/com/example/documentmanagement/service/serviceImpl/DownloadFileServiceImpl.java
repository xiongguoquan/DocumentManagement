package com.example.documentmanagement.service.serviceImpl;

import com.example.documentmanagement.mapper.DownloadFileMapper;
import com.example.documentmanagement.po.DownloadFile;
import com.example.documentmanagement.po.File;
import com.example.documentmanagement.po.UserId_FileId;
import com.example.documentmanagement.service.DownLoadFileStoreService;
import com.example.documentmanagement.service.DownloadFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class DownloadFileServiceImpl implements DownloadFileService {
    int userId;
    @Autowired
    private DownloadFileMapper downloadFileMapper;
    @Autowired
    DownLoadFileStoreService downLoadFileStoreService;
    @Override
    public List<DownloadFile> findDownloadFilesByUserId(int userId) {
        return downloadFileMapper.findDownloadFilesByUserId(userId);
    }

    @Override
    public int addDownloadFile(DownloadFile downloadFile) {
        int fileId=downloadFile.getFile().getFileId();
        System.out.println(userId);
        DownloadFile downloadFile1=downloadFileMapper.findDownloadFilesByUserIdAndFileId(new UserId_FileId(userId,fileId));
        if (downloadFile1!=null)
            return 0;
        File file=downLoadFileStoreService.findFileFromStoreByFileId(fileId);
        if (file==null){
            downLoadFileStoreService.addDownLoadFileToStore(downloadFile.getFile());
        }
       return downloadFileMapper.addDownloadFile(downloadFile);
    }


    @Override
    public int deleteFileByDownLoadId(int downLoadId) {
        DownloadFile downloadFile = downloadFileMapper.findFilesByDownLoadId(downLoadId);
        int fileId = downloadFile.getFile().getFileId();
        System.out.println("fileId:" + fileId);
        int res = downloadFileMapper.deleteFileByDownLoadId(downLoadId);
        List<DownloadFile> downloadFileList = downloadFileMapper.findDownLoadFilesByFileId(fileId);
        boolean flag = (downloadFileList.isEmpty());
        if (flag) {
            System.out.println("downloadFileList==null");
            int res1 = downLoadFileStoreService.deleteFileFromStore(fileId);
            System.out.println((res1 == 1));
        }
        if (!flag) {
            for (DownloadFile downloadFile1:downloadFileList){
                System.out.println(downloadFile1.toString());
            }
            System.out.println("downloadFileList!=null");
        }
        return 1;
    }
    @Override
    public DownloadFile findDownloadFilesByUserIdAndFileId(UserId_FileId uf) {
        return downloadFileMapper.findDownloadFilesByUserIdAndFileId(uf);
    }

    @Override
    public DownloadFile findFilesByDownLoadId(int downLoadId) {
        return downloadFileMapper.findFilesByDownLoadId(downLoadId);
    }

    @Override
    public List<DownloadFile> findDownLoadFilesByFileId(int fileId) {
        return downloadFileMapper.findDownLoadFilesByFileId(fileId);
    }

    @Override
    public void initUserId(int userId) {
        this.userId=userId;
    }

}