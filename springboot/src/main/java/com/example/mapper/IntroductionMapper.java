package com.example.mapper;

import com.example.entity.Admin;
import com.example.entity.Introduction;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;

import java.util.List;

public interface IntroductionMapper {
    List<Introduction> selectAll(Introduction introduction);

    Introduction selectById(Integer id);

    void insert(Introduction introduction);


    void update(Introduction introduction);

    @Delete("delete from `introduction` where `id`=#{id}")
    void delete(Integer id);
}
