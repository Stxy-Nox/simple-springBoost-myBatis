package com.crud.service;

import com.crud.pojo.User;

import java.util.List;

/**
 * ClassName:UserService
 * Description:
 *
 * @Author 王硕斌
 * @Create 2025/10/19 17:01
 * @Version 1.0
 */
public interface UserService {
    void insert(User user);

    void deleteById(Integer id);

    void update(User user);

    List<User> selectAll();
}
