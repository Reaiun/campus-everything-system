package com.example.controller;


import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.example.common.Result;
import com.example.entity.*;
import com.example.service.BookService;
import com.example.service.UserService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/book")
public class BookController {

    @Resource
    BookService bookService;

    @GetMapping("/selectAll")
    public Result selectAll(Book book){
        List<Book> list=bookService.selectAll(book);
        return Result.success(list);
    }

    @GetMapping("/selectPage")
    public Result selectPage(@RequestParam(required = false) Integer currentPage,
                             @RequestParam(required = false) Integer pageSize,
                             Book book)
    {
        PageInfo<Book> pageInfo=bookService.selectPage(currentPage, pageSize, book);
        return Result.success(pageInfo);
    }

    @PostMapping("/add")
    public Result add(@RequestBody Book book){
        bookService.add(book);
        return Result.success(book);
    }

    @PutMapping("/update")
    public Result update(@RequestBody Book book){
        bookService.update(book);
        return Result.success(book);
    }


    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id){
        bookService.delete(id);
        return Result.success();
    }

    @DeleteMapping("/deleteBatch")
    public Result delBatch(@RequestBody List<Book> list){
        bookService.delBatch(list);
        return Result.success();
    }


}
