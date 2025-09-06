package com.example.documentmanagement.service.serviceImpl;

import com.example.documentmanagement.mapper.RecycleFileMapper;
import com.example.documentmanagement.po.RecycleFile;
import com.example.documentmanagement.service.RecycleFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class RecycleFileServiceImpl implements RecycleFileService {

    @Autowired
    private RecycleFileMapper recycleFileMapper;

    @Override
    public List<RecycleFile> findAllRecycleFiles() {
        return recycleFileMapper.findAllRecycleFiles();
    }

    @Override
    public int addRecycleFile(RecycleFile recycleFile) {
        return recycleFileMapper.addRecycleFile(recycleFile);
    }

    @Override
    public int deleteRecycleFile(int recycleId) {
        return recycleFileMapper.deleteRecycleFile(recycleId);
    }
    @Override
    public int deleteRecycleFileByLoginName(String loginName){
        return recycleFileMapper.deleteRecycleFileByLoginName(loginName);
    }
    @Override
    public RecycleFile findRecycleFileById(int recycleId){
        return recycleFileMapper.findRecycleFileById(recycleId);
    }
}
