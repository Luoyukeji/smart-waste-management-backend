# 智能垃圾分类管理系统

基于Spring Boot 3.2.x和Spring Cloud 2023.x的微服务架构智能垃圾分类管理系统。

## 项目结构

```
smart-waste-management/
├── pom.xml                          # 父项目配置
├── README.md                        # 项目说明文档
├── smart-waste-common/              # 公共模块
├── smart-waste-gateway/             # 网关服务 (端口: 8080)
├── smart-waste-user/                # 用户服务 (端口: 8001)
└── smart-waste-device/              # 设备服务 (端口: 8002)
```

## 技术栈

- **Spring Boot**: 3.2.0
- **Spring Cloud**: 2023.0.0
- **Java**: 17
- **Maven**: 3.8+

## 版本管理

父项目统一管理所有依赖版本，确保各模块版本一致性。

### 核心版本
- Spring Boot: 3.2.0
- Spring Cloud: 2023.0.0
- Java: 17

### 常用依赖版本
- MyBatis Plus: 3.5.4.1
- Knife4j: 4.3.0
- MySQL: 8.0.33
- Redis: 3.2.4
- FastJSON: 2.0.42
- Hutool: 5.8.22
- JWT: 0.12.3

## 开发环境要求

- JDK 17+
- Maven 3.8+
- MySQL 8.0+
- Redis 6.0+

## 快速开始

### 1. 克隆项目
```bash
git clone <项目地址>
cd smart-waste-management
```

### 2. 编译项目
```bash
mvn clean compile
```

### 3. 安装依赖
```bash
mvn clean install
```

## 模块说明

### smart-waste-common (公共模块)
- 公共工具类
- 统一响应格式
- 异常处理
- 常量定义

### smart-waste-gateway (网关服务)
- 端口: 8080
- API路由转发
- 统一认证鉴权
- 请求日志记录

### smart-waste-user (用户服务)
- 端口: 8001
- 用户注册登录
- 用户信息管理
- 账户积分管理

### smart-waste-device (设备服务)
- 端口: 8002
- 站点设备管理
- 设备状态监控
- 设备控制指令

## 后续开发计划

根据需求文档，后续将添加以下服务模块：

- smart-waste-order (订单服务) - 端口: 8003
- smart-waste-alert (告警服务) - 端口: 8004
- smart-waste-statistics (统计服务) - 端口: 8005
- smart-waste-config (配置服务) - 端口: 8006
- smart-waste-content (内容服务) - 端口: 8007

## 数据库配置

每个服务使用独立的数据库：

```sql
-- 用户服务数据库
CREATE DATABASE smart_waste_user;

-- 设备服务数据库
CREATE DATABASE smart_waste_device;

-- 其他服务数据库将在后续模块中创建
```

## 注意事项

1. 本项目采用微服务架构，各服务独立部署
2. 使用Nacos作为服务注册中心
3. 网关服务作为统一入口
4. 各服务间通过OpenFeign进行调用

## 许可证

MIT License