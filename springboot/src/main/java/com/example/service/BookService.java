package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.Account;
import com.example.entity.Book;
import com.example.entity.User;
import com.example.exception.CustomerException;
import com.example.mapper.BookMapper;
import com.example.utils.TokenUtils;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.apache.el.parser.Token;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Resource
    BookMapper bookMapper;

    public List<Book> selectAll(Book book) {
        return bookMapper.selectAll(book);
    }

    public void delete(Integer id) {
        bookMapper.delete(id);
    }
    public void delBatch(List<Book> list){
        for (Book book : list) {
            delete(book.getId());
        }
    }

    public void add(Book book){
        Account currentUser= TokenUtils.getCurrentUser();
        if("USER".equals(currentUser.getRole())){
            throw new CustomerException("500","您的角色暂无权限操作");
        }

        bookMapper.insert(book);
    }

    public void update(Book book){
        bookMapper.update(book);
    }
    public PageInfo<Book> selectPage(Integer currentPage, Integer pageSize, Book book){
        PageHelper.startPage(currentPage,pageSize);
        List<Book> list = bookMapper.selectAll(book);
        return PageInfo.of(list);
    }
}
