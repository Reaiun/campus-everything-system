package com.example.mapper;

import com.example.entity.User;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;

import java.util.List;

public interface UserMapper {

    List<User> selectAll(User user);

    @Insert("insert into `user`(`username`,`name`,`password`,`email`,`phone`,`role`,`avatar`)" +
            "values (#{username},#{name},#{password},#{email},#{phone},#{role},#{avatar})")
    void insert(User user);

    User selectByUsername(String username);

    User selectById(Integer id);

    void update(User user);

    @Delete("delete from `user` where `id`=#{id}")
    void delete(Integer id);
}
