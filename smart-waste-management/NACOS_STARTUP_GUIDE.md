# Nacos注册中心本地启动指南

## 1. 下载Nacos

### 方式一：官网下载
1. 访问Nacos官网：https://nacos.io/zh-cn/
2. 下载最新版本（推荐2.2.3或更高版本）
3. 解压到本地目录

### 方式二：GitHub下载
```bash
# 下载地址
https://github.com/alibaba/nacos/releases

# 下载nacos-server-2.2.3.zip（Windows版本）
```

## 2. 启动Nacos服务器

### Windows系统
```cmd
# 进入Nacos解压目录
cd D:\nacos\bin

# 单机模式启动（推荐开发环境）
startup.cmd -m standalone

# 或者直接双击startup.cmd文件
```

### Linux/Mac系统
```bash
# 进入Nacos解压目录
cd /usr/local/nacos/bin

# 单机模式启动
sh startup.sh -m standalone
```

## 3. 访问Nacos控制台

- **地址**：http://localhost:8848/nacos
- **默认用户名**：nacos
- **默认密码**：nacos

## 4. 验证服务注册

### 启动网关服务
```bash
# 在项目根目录执行
mvn clean compile

# 启动网关服务
cd smart-waste-gateway
mvn spring-boot:run
```

### 检查服务注册
1. 登录Nacos控制台
2. 点击"服务管理" -> "服务列表"
3. 应该能看到 `smart-waste-gateway` 服务
4. 服务状态应为"健康"

## 5. 常见问题解决

### 端口占用问题
如果8848端口被占用，可以修改Nacos端口：
```bash
# 修改conf/application.properties
server.port=8849
```

### 内存不足问题
如果启动失败，可以调整JVM参数：
```bash
# 修改bin/startup.cmd中的JVM参数
set "JAVA_OPT=%JAVA_OPT% -Xms512m -Xmx512m"
```

### 数据库连接问题（可选）
默认使用嵌入式数据库，如需使用MySQL：
1. 创建数据库 `nacos`
2. 执行 `conf/nacos-mysql.sql` 初始化表结构
3. 修改 `conf/application.properties` 配置数据库连接

## 6. 开发环境配置建议

### 使用Docker启动（推荐）
```bash
# 拉取Nacos镜像
docker pull nacos/nacos-server:latest

# 启动Nacos容器
docker run -d \
  --name nacos \
  -p 8848:8848 \
  -e MODE=standalone \
  nacos/nacos-server:latest
```

### IDE配置
在IntelliJ IDEA中，可以配置运行配置：
- 运行网关服务时，确保Nacos服务器已启动
- 检查应用日志，确认服务注册成功

## 7. 服务注册验证命令

```bash
# 检查服务健康状态
curl http://localhost:8848/nacos/v1/ns/instance/list?serviceName=smart-waste-gateway

# 预期返回结果示例
{
  "hosts": [
    {
      "ip": "192.168.1.100",
      "port": 8080,
      "healthy": true,
      "serviceName": "smart-waste-gateway"
    }
  ]
}
```

## 8. 注意事项

1. **防火墙设置**：确保8848端口可访问
2. **网络连接**：确保本地网络正常
3. **Java版本**：Nacos需要Java 8或更高版本
4. **服务发现**：网关启动后需要等待几秒钟才能完成服务注册
5. **健康检查**：Nacos会定期检查服务健康状态

## 9. 下一步

成功配置Nacos后，可以继续开发其他微服务模块：
1. 用户服务（smart-waste-user）
2. 设备服务（smart-waste-device）
3. 订单服务等

每个服务都需要添加Nacos客户端依赖和配置，注册到同一个Nacos服务器。