package com.example.mapper;

import com.example.entity.Apply;
import org.apache.ibatis.annotations.Delete;

import java.util.List;

public interface ApplyMapper {
    List<Apply> selectAll(Apply apply);

    void insert(Apply apply);


    void update(Apply apply);

    @Delete("delete from `apply` where `id`=#{id}")
    void delete(Integer id);
}
