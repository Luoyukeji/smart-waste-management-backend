package com.smartwaste.user.controller;

import com.smartwaste.common.result.Result;
import com.smartwaste.user.dto.LoginRequest;
import com.smartwaste.user.entity.User;
import com.smartwaste.user.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.List;

/**
 * 用户控制器
 * 
 * @author SmartWaste Team
 * @version 1.0.0
 */
@Slf4j
@Validated
@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 获取所有用户列表
     * GET /users
     * 
     * @return 用户列表
     */
    @GetMapping
    public Result<List<User>> getAllUsers() {
        log.info("获取所有用户列表");
        try {
            List<User> users = userService.getAllUsers();
            return Result.success(users);
        } catch (Exception e) {
            log.error("获取用户列表失败", e);
            return Result.error("获取用户列表失败");
        }
    }

    /**
     * 根据ID获取用户
     * GET /users/{id}
     * 
     * @param id 用户ID
     * @return 用户信息
     */
    @GetMapping("/{id}")
    public Result<User> getUserById(@PathVariable @NotNull(message = "用户ID不能为空") Long id) {
        log.info("根据ID获取用户，用户ID：{}", id);
        try {
            User user = userService.getUserById(id);
            if (user == null) {
                return Result.error(404, "用户不存在");
            }
            return Result.success(user);
        } catch (Exception e) {
            log.error("获取用户失败，用户ID：{}", id, e);
            return Result.error("获取用户失败");
        }
    }

    /**
     * 创建用户
     * POST /users
     * 
     * @param user 用户信息
     * @return 操作结果
     */
    @PostMapping
    public Result<Boolean> createUser(@RequestBody @Valid User user) {
        log.info("创建用户，用户名：{}", user.getUsername());
        try {
            boolean result = userService.createUser(user);
            if (result) {
                return Result.success("创建用户成功", true);
            } else {
                return Result.error("创建用户失败");
            }
        } catch (Exception e) {
            log.error("创建用户失败，用户名：{}", user.getUsername(), e);
            return Result.error("创建用户失败");
        }
    }

    /**
     * 更新用户
     * PUT /users/{id}
     * 
     * @param id 用户ID
     * @param user 用户信息
     * @return 操作结果
     */
    @PutMapping("/{id}")
    public Result<Boolean> updateUser(@PathVariable @NotNull(message = "用户ID不能为空") Long id, 
                                   @RequestBody @Valid User user) {
        log.info("更新用户，用户ID：{}", id);
        try {
            user.setId(id);
            boolean result = userService.updateUser(user);
            if (result) {
                return Result.success("更新用户成功", true);
            } else {
                return Result.error("更新用户失败");
            }
        } catch (Exception e) {
            log.error("更新用户失败，用户ID：{}", id, e);
            return Result.error("更新用户失败");
        }
    }

    /**
     * 删除用户
     * DELETE /users/{id}
     * 
     * @param id 用户ID
     * @return 操作结果
     */
    @DeleteMapping("/{id}")
    public Result<Boolean> deleteUser(@PathVariable @NotNull(message = "用户ID不能为空") Long id) {
        log.info("删除用户，用户ID：{}", id);
        try {
            boolean result = userService.deleteUser(id);
            if (result) {
                return Result.success("删除用户成功", true);
            } else {
                return Result.error("删除用户失败");
            }
        } catch (Exception e) {
            log.error("删除用户失败，用户ID：{}", id, e);
            return Result.error("删除用户失败");
        }
    }

    /**
     * 用户登录
     * POST /users/login
     * 
     * @param loginRequest 登录请求
     * @return 登录结果，成功返回token
     */
    @PostMapping("/login")
    public Result<String> login(@RequestBody @Valid LoginRequest loginRequest) {
        log.info("用户登录，用户名：{}", loginRequest.getUsername());
        try {
            String token = userService.login(loginRequest.getUsername(), loginRequest.getPassword());
            if (token != null) {
                return Result.success("登录成功", token);
            } else {
                return Result.error("用户名或密码错误");
            }
        } catch (Exception e) {
            log.error("登录失败，用户名：{}", loginRequest.getUsername(), e);
            return Result.error("登录失败");
        }
    }

    /**
     * 检查用户是否存在
     * GET /users/check/{userId}
     * 
     * @param userId 用户ID
     * @return 检查结果
     */
    @GetMapping("/check/{userId}")
    public Result<Boolean> checkUserExists(@PathVariable @NotNull(message = "用户ID不能为空") Long userId) {
        log.info("检查用户是否存在，用户ID：{}", userId);
        try {
            boolean exists = userService.checkUserExists(userId);
            return Result.success(exists ? "用户存在" : "用户不存在", exists);
        } catch (Exception e) {
            log.error("检查用户存在性失败，用户ID：{}", userId, e);
            return Result.error("检查用户存在性失败");
        }
    }
}