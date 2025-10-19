package com.crud.controller;

import com.crud.pojo.User;
import com.crud.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * ClassName:UserController
 * Description:
 *
 * @Author 王硕斌
 * @Create 2025/10/19 17:02
 * @Version 1.0
 */
@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;

    @RequestMapping("/insert")
    public String insert(User user) {
        userService.insert(user);
        return "success";
    }

    @RequestMapping("/deleteById")
    public String deleteById(Integer id) {
        userService.deleteById(id);
        return "success";
    }

    @RequestMapping("/update")
    public String updateById(User user) {
        userService.update(user);
        return "success";
    }

    @RequestMapping("/selectAll")
    public List<User> selectAll() {
        return userService.selectAll();
    }
}
