package com.example.service;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.example.entity.Account;
import com.example.entity.Book;
import com.example.entity.Record;
import com.example.entity.User;
import com.example.exception.CustomerException;
import com.example.mapper.BookMapper;
import com.example.mapper.RecordMapper;
import com.example.utils.TokenUtils;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.apache.el.parser.Token;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class RecordService {

    @Resource
    RecordMapper recordMapper;
    @Resource
    BookMapper bookMapper;

    public List<Record> selectAll(Record record) {

        return recordMapper.selectAll(record);
    }

    public void delete(Integer id) {
        recordMapper.delete(id);
    }
    public void delBatch(List<Record> list){
        for (Record record : list) {
            delete(record.getId());
        }
    }

    public void add(Record record){

        record.setTime(DateUtil.now());
        Book book=bookMapper.selectById(record.getBookId());
        if(ObjectUtil.isNotEmpty(book)){
            book.setNum(book.getNum()-1);
            bookMapper.update(book);
        }
        recordMapper.insert(record);
    }

    public void update(Record record){
        Account account=TokenUtils.getCurrentUser();
        if("ADMIN".equals(account.getRole()) && "审核拒绝".equals(record.getStatus())){
            Book book=bookMapper.selectById(record.getBookId());
            if(ObjectUtil.isNotEmpty(book)){
                book.setNum(book.getNum()+1);
                bookMapper.update(book);
            }
        }
        recordMapper.update(record);
    }
    public PageInfo<Record> selectPage(Integer currentPage, Integer pageSize, Record record){
        Account account=TokenUtils.getCurrentUser();

        if("USER".equals(account.getRole())){
            record.setUserId(account.getId());
        }
        PageHelper.startPage(currentPage,pageSize);
        List<Record> list = recordMapper.selectAll(record);
        return PageInfo.of(list);
    }
}
