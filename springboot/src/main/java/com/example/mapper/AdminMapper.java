package com.example.mapper;

import com.example.entity.Account;
import com.example.entity.Admin;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;

import java.util.List;

public interface AdminMapper {

    List<Admin> selectAll(Admin admin);

    @Insert("insert into `admin`(`username`,`name`,`password`,`email`,`phone`,`role`,`avatar`)" +
            "values (#{username},#{name},#{password},#{email},#{phone},#{role},#{avatar})")
    void insert(Admin admin);

    Admin selectByUsername(String username);

    Admin selectById(Integer id);

    void update(Admin admin);

    @Delete("delete from `admin` where `id`=#{id}")
    void delete(Integer id);
}
