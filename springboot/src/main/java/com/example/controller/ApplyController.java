package com.example.controller;



import com.example.common.Result;
import com.example.entity.*;
import com.example.service.ApplyService;
import com.example.service.UserService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/apply")
public class ApplyController {

    @Resource
    ApplyService applyService;

    @GetMapping("/selectAll")
    public Result selectAll(Apply apply){
        List<Apply> list=applyService.selectAll(apply);
        return Result.success(list);
    }

    @GetMapping("/selectPage")
    public Result selectPage(@RequestParam(required = false) Integer currentPage,
                             @RequestParam(required = false) Integer pageSize,
                             Apply apply)
    {
        PageInfo<Apply> pageInfo=applyService.selectPage(currentPage, pageSize, apply);
        return Result.success(pageInfo);
    }

    @PostMapping("/add")
    public Result add(@RequestBody Apply apply){
        applyService.add(apply);
        return Result.success(apply);
    }

    @PutMapping("/update")
    public Result update(@RequestBody Apply apply){
        applyService.update(apply);
        return Result.success(apply);
    }


    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id){
        applyService.delete(id);
        return Result.success();
    }

    @DeleteMapping("/deleteBatch")
    public Result delBatch(@RequestBody List<Apply> list){
        applyService.delBatch(list);
        return Result.success();
    }


}
