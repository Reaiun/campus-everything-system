package com.example.controller;


import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.example.common.Result;
import com.example.entity.*;
import com.example.entity.Record;
import com.example.service.RecordService;
import com.example.service.UserService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/record")
public class RecordController {

    @Resource
    RecordService recordService;

    @GetMapping("/selectAll")
    public Result selectAll(Record record){
        List<Record> list=recordService.selectAll(record);
        return Result.success(list);
    }

    @GetMapping("/selectPage")
    public Result selectPage(@RequestParam(required = false) Integer currentPage,
                             @RequestParam(required = false) Integer pageSize,
                             Record record)
    {
        PageInfo<Record> pageInfo=recordService.selectPage(currentPage, pageSize, record);
        return Result.success(pageInfo);
    }

    @PostMapping("/add")
    public Result add(@RequestBody Record record){
        recordService.add(record);
        return Result.success(record);
    }

    @PutMapping("/update")
    public Result update(@RequestBody Record record){
        recordService.update(record);
        return Result.success(record);
    }


    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id){
        recordService.delete(id);
        return Result.success();
    }

    @DeleteMapping("/deleteBatch")
    public Result delBatch(@RequestBody List<Record> list){
        recordService.delBatch(list);
        return Result.success();
    }


}
