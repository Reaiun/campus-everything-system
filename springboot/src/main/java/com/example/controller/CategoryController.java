package com.example.controller;

import com.example.common.Result;
import com.example.entity.*;
import com.example.service.CategoryService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Resource
    CategoryService categoryService;

    @GetMapping("/selectAll")
    public Result selectAll(Category category){
        List<Category> list=categoryService.selectAll(category);
        return Result.success(list);
    }

    @GetMapping("/selectPage")
    public Result selectPage(@RequestParam(required = false) Integer currentPage,
                             @RequestParam(required = false) Integer pageSize,
                             Category category)
    {
        PageInfo<Category> pageInfo=categoryService.selectPage(currentPage, pageSize, category);
        return Result.success(pageInfo);
    }

    @PostMapping("/add")
    public Result add(@RequestBody Category category){
        categoryService.add(category);
        return Result.success(category);
    }

    @PutMapping("/update")
    public Result update(@RequestBody Category category){
        categoryService.update(category);
        return Result.success(category);
    }


    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id){
        categoryService.delete(id);
        return Result.success();
    }

    @DeleteMapping("/deleteBatch")
    public Result delBatch(@RequestBody List<Category> list){
        categoryService.delBatch(list);
        return Result.success();
    }


}
