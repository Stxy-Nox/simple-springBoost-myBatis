package com.crud.mapper;

import com.crud.pojo.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * ClassName:UserMapper
 * Description:
 *
 * @Author 王硕斌
 * @Create 2025/10/19 15:44
 * @Version 1.0
 */
public interface UserMapper {
    void insert(User user);

    void deleteById(Integer id);

    void update(User user);

    List<User> selectAll();
}
