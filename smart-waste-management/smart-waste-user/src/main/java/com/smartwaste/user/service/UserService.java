package com.smartwaste.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.smartwaste.user.entity.User;

import java.util.List;

/**
 * 用户服务接口
 * 
 * @author SmartWaste Team
 * @version 1.0.0
 */
public interface UserService extends IService<User> {

    /**
     * 获取所有用户列表
     * 
     * @return 用户列表
     */
    List<User> getAllUsers();

    /**
     * 根据ID获取用户
     * 
     * @param id 用户ID
     * @return 用户信息
     */
    User getUserById(Long id);

    /**
     * 创建用户
     * 
     * @param user 用户信息
     * @return 是否成功
     */
    boolean createUser(User user);

    /**
     * 更新用户
     * 
     * @param user 用户信息
     * @return 是否成功
     */
    boolean updateUser(User user);

    /**
     * 根据ID删除用户
     * 
     * @param id 用户ID
     * @return 是否成功
     */
    boolean deleteUser(Long id);

    /**
     * 用户登录
     * 
     * @param username 用户名
     * @param password 密码
     * @return 登录成功返回token，失败返回null
     */
    String login(String username, String password);

    /**
     * 验证token是否有效
     * 
     * @param userId 用户ID
     * @param token 待验证的token
     * @return true表示token有效，false表示token无效
     */
    boolean validateToken(Long userId, String token);

    /**
     * 检查用户是否存在
     * 
     * @param userId 用户ID
     * @return true表示用户存在，false表示用户不存在
     */
    boolean checkUserExists(Long userId);
}