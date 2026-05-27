package com.example.controller;

import com.example.common.Result;
import com.example.entity.*;
import com.example.service.IntroductionService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/introduction")
public class IntroductionController {

    @Resource
    IntroductionService introductionService;

    @GetMapping("/selectAll")
    public Result selectAll(Introduction introduction){
        List<Introduction> list=introductionService.selectAll(introduction);
        return Result.success(list);
    }

    @GetMapping("/selectPage")
    public Result selectPage(@RequestParam(required = false) Integer currentPage,
                             @RequestParam(required = false) Integer pageSize,
                             Introduction introduction)
    {
        PageInfo<Introduction> pageInfo=introductionService.selectPage(currentPage, pageSize, introduction);
        return Result.success(pageInfo);
    }

    @PostMapping("/add")
    public Result add(@RequestBody Introduction introduction){
        introductionService.add(introduction);
        return Result.success(introduction);
    }

    @PutMapping("/update")
    public Result update(@RequestBody Introduction introduction){
        introductionService.update(introduction);
        return Result.success(introduction);
    }


    @GetMapping("/selectById")
    public Result selectById(@RequestParam Integer id) {
        Introduction introduction = introductionService.selectById(id);
        return Result.success(introduction);
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id){
        introductionService.delete(id);
        return Result.success();
    }

    @DeleteMapping("/deleteBatch")
    public Result delBatch(@RequestBody List<Introduction> list){
        introductionService.delBatch(list);
        return Result.success();
    }


}
