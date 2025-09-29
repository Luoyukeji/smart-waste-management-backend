# 基础架构验证指南

## 环境要求检查

### ✅ 当前环境状态
- **Java版本**: 1.8.0_121 (Java 8) - ✅ 匹配
- **项目要求**: Java 8 - ✅ 符合要求
- **Maven版本**: 3.6.1 - ✅ 符合要求

### ✅ 配置验证结果
- **Spring Boot版本**: 2.7.18 - ✅ 兼容Java 8
- **Spring Cloud版本**: 2021.0.8 - ✅ 兼容Spring Boot 2.7.18
- **Spring Cloud Alibaba版本**: 2021.0.5.0 - ✅ 兼容Spring Cloud 2021.0.8
- **项目编译**: ✅ 成功

### 2. Maven验证
```bash
# 检查Maven版本
mvn -version

# 预期输出包含Java 17信息
```

## 启动验证流程

### 第一步：启动Nacos
```bash
# 进入Nacos安装目录的bin文件夹
cd D:\\nacos\\bin

# 单机模式启动Nacos
startup.cmd -m standalone

# 验证Nacos启动
# 访问：http://localhost:8848/nacos
# 用户名/密码：nacos/nacos
```

### 第二步：编译项目
```bash
# 进入项目根目录
cd d:\\20853\\Desktop\\swm\\smart-waste-management

# 清理并编译项目
mvn clean compile -DskipTests

# 预期输出：BUILD SUCCESS
```

### 第三步：启动网关服务
```bash
# 进入网关模块目录
cd smart-waste-gateway

# 启动网关服务
mvn spring-boot:run

# 观察启动日志，确认无错误
```

## 验证步骤

### 1. 网关健康检查
```bash
# 新开终端窗口执行
curl http://localhost:8080/actuator/health

# 预期返回：{"status":"UP"}
```

### 2. Nacos服务注册验证
1. 浏览器访问：http://localhost:8848/nacos
2. 登录（nacos/nacos）
3. 进入"服务管理" -> "服务列表"
4. 确认看到 `smart-waste-gateway` 服务
5. 服务状态应为"健康"

### 3. 网关路由验证
```bash
# 检查网关路由配置
curl http://localhost:8080/actuator/gateway/routes

# 预期返回当前路由配置（可能为空）
```

## 问题排查

### 如果Java版本不正确
1. 下载Java 17：https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html
2. 设置JAVA_HOME环境变量
3. 更新PATH环境变量

### 如果Nacos无法启动
1. 检查8848端口是否被占用：`netstat -ano | findstr 8848`
2. 检查防火墙设置
3. 尝试使用其他端口：修改Nacos的`conf/application.properties`中的`server.port`

### 如果编译失败
1. 检查网络连接
2. 清理本地Maven仓库：`mvn dependency:purge-local-repository`
3. 重新下载依赖：`mvn clean compile -U`

### 如果服务注册失败
1. 检查网关日志中的错误信息
2. 确认Nacos服务器地址配置正确
3. 检查网络连通性：`ping localhost`

## 成功标志

✅ **环境验证通过**：Java 17、Maven正常
✅ **Nacos启动成功**：控制台可访问
✅ **项目编译成功**：BUILD SUCCESS
✅ **网关启动成功**：无错误日志
✅ **服务注册成功**：Nacos显示网关服务
✅ **健康检查通过**：返回UP状态

## 下一步行动

所有验证通过后，可以开始开发其他微服务模块：
1. 用户服务（smart-waste-user）
2. 设备服务（smart-waste-device）
3. 订单服务等

每个新服务都需要：
- 添加Nacos客户端依赖
- 配置服务注册信息
- 设置正确的服务端口