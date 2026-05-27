package com.example.mapper;

import com.example.entity.Admin;
import com.example.entity.Record;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;

import java.util.List;

public interface RecordMapper {
    List<Record> selectAll(Record notice);

    void insert(Record record);


    void update(Record record);

    @Delete("delete from `record` where `id`=#{id}")
    void delete(Integer id);
}
