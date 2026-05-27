package com.example.mapper;

import com.example.entity.Admin;
import com.example.entity.Notice;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;

import java.util.List;

public interface NoticeMapper {
    List<Notice> selectAll(Notice notice);

    void insert(Notice notice);


    void update(Notice notice);

    @Delete("delete from `notice` where `id`=#{id}")
    void delete(Integer id);
}
