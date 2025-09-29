package com.smartwaste.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.smartwaste.user.entity.User;
import com.smartwaste.user.exception.BusinessException;
import com.smartwaste.user.mapper.UserMapper;
import com.smartwaste.user.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;/**
 * 用户服务实现类
 * 
 * @author SmartWaste Team
 * @version 1.0.0
 */
@Slf4j
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public List<User> getAllUsers() {
        log.info("获取所有用户列表");
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getDeleted, 0);
        return this.list(queryWrapper);
    }

    @Override
    public User getUserById(Long id) {
        log.info("根据ID获取用户，用户ID：{}", id);
        if (id == null) {
            throw new BusinessException("用户ID不能为空");
        }
        
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getId, id)
                   .eq(User::getDeleted, 0);
        User user = this.getOne(queryWrapper);
        
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        
        return user;
    }

    @Override
    public boolean createUser(User user) {
        log.info("创建用户，用户名：{}", user.getUsername());
        if (user == null) {
            throw new BusinessException("用户信息不能为空");
        }
        
        // 检查用户名是否已存在
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, user.getUsername())
                   .eq(User::getDeleted, 0);
        User existingUser = this.getOne(queryWrapper);
        if (existingUser != null) {
            throw new BusinessException("用户名已存在");
        }
        
        // 设置默认值
        if (user.getUserType() == null) {
            user.setUserType(0); // 默认普通用户
        }
        if (user.getStatus() == null) {
            user.setStatus(1); // 默认启用
        }
        user.setDeleted(0);
        
        return this.save(user);
    }

    @Override
    public boolean updateUser(User user) {
        log.info("更新用户，用户ID：{}", user.getId());
        if (user == null || user.getId() == null) {
            throw new BusinessException("用户信息或用户ID不能为空");
        }
        
        // 检查用户是否存在
        User existingUser = getUserById(user.getId());
        if (existingUser == null) {
            throw new BusinessException("用户不存在");
        }
        
        // 检查用户名是否与其他用户重复
        if (user.getUsername() != null && !user.getUsername().equals(existingUser.getUsername())) {
            LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(User::getUsername, user.getUsername())
                       .ne(User::getId, user.getId())
                       .eq(User::getDeleted, 0);
            User duplicateUser = this.getOne(queryWrapper);
            if (duplicateUser != null) {
                throw new BusinessException("用户名已存在");
            }
        }
        
        return this.updateById(user);
    }

    @Override
    public boolean deleteUser(Long id) {
        log.info("删除用户，用户ID：{}", id);
        if (id == null) {
            throw new BusinessException("用户ID不能为空");
        }
        
        User user = getUserById(id);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        
        // 逻辑删除
        user.setDeleted(1);
        return this.updateById(user);
    }

    @Override
    public String login(String username, String password) {
        log.info("用户登录，用户名：{}", username);
        
        if (username == null || username.trim().isEmpty()) {
            throw new BusinessException("用户名不能为空");
        }
        
        if (password == null || password.trim().isEmpty()) {
            throw new BusinessException("密码不能为空");
        }
        
        // 根据用户名查询用户
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, username)
                   .eq(User::getDeleted, 0)
                   .eq(User::getStatus, 1);
        User user = this.getOne(queryWrapper);
        
        if (user == null) {
            throw new BusinessException("用户名或密码错误");
        }
        
        // 验证密码（简单字符串比较）
        if (!password.equals(user.getPassword())) {
            throw new BusinessException("用户名或密码错误");
        }
        
        // 登录成功，生成UUID作为token
        String token = java.util.UUID.randomUUID().toString();
        log.info("用户登录成功，用户名：{}，token：{}", username, token);
        
        return token;
    }
}