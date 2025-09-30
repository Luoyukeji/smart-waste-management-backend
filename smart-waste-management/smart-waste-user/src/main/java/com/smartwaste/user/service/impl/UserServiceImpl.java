package com.smartwaste.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.smartwaste.common.util.RedisUtil;
import com.smartwaste.user.entity.User;
import com.smartwaste.user.exception.BusinessException;
import com.smartwaste.user.mapper.UserMapper;
import com.smartwaste.user.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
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

    @Autowired
    private RedisUtil redisUtil;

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
        
        // 将token存入Redis，key格式：token:{userId}，过期时间：2小时
        String redisKey = "token:" + user.getId();
        redisUtil.set(redisKey, token, 7200); // 7200秒 = 2小时
        log.info("Token已存入Redis，key：{}，过期时间：2小时", redisKey);
        
        return token;
    }

    /**
     * 验证token是否有效
     * 
     * @param userId 用户ID
     * @param token 待验证的token
     * @return true表示token有效，false表示token无效
     */
    public boolean validateToken(Long userId, String token) {
        log.info("验证token，用户ID：{}，token：{}", userId, token);
        
        if (userId == null || token == null || token.trim().isEmpty()) {
            log.warn("用户ID或token为空，验证失败");
            return false;
        }
        
        // 从Redis中获取存储的token
        String redisKey = "token:" + userId;
        String storedToken = (String) redisUtil.get(redisKey);
        
        if (storedToken == null) {
            log.warn("Redis中未找到用户ID：{}对应的token", userId);
            return false;
        }
        
        // 比较token是否匹配
        boolean isValid = storedToken.equals(token);
        log.info("Token验证结果：{}", isValid ? "有效" : "无效");
        
        return isValid;
    }

    @Override
    public boolean checkUserExists(Long userId) {
        log.info("检查用户是否存在，用户ID：{}", userId);
        
        if (userId == null) {
            log.warn("用户ID为空，用户不存在");
            return false;
        }
        
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getId, userId)
                   .eq(User::getDeleted, 0);
        User user = this.getOne(queryWrapper);
        
        boolean exists = user != null;
        log.info("用户存在性检查结果：{}，用户ID：{}", exists ? "存在" : "不存在", userId);
        
        return exists;
    }
}