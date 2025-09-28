# smart-waste-management-backend
### 智能垃圾分类管理系统 - 项目简介

**项目名称**：`smart-waste-management-backend`  

**核心技术栈**：  
- 框架：Spring Boot 3.2.x  
- 数据库：MySQL 8.0（主数据存储） + Redis 6.0（缓存）  
- 安全框架：Spring Security + JWT（认证授权）  
- ORM：MyBatis-Plus 3.5.x（数据访问层简化）  
- 中间件：RabbitMQ 3.12（消息队列）、XXL-Job（定时任务）、阿里云OSS（文件存储）  
- 监控与日志：Spring Boot Actuator + Micrometer（监控）、Logback + ELK（日志收集分析）  
- API文档：Knife4j（基于Swagger3）  


**项目简介**：  
该项目为智能垃圾分类管理系统的后端服务，采用分层架构与微服务思想设计，包含公共模块、认证服务、用户服务、设备管理服务、订单服务、站点服务等核心模块（详见`smart-waste-management`模块划分）。  
主要功能涵盖：  
- 用户与权限管理（基于RBAC模型）  
- 智能设备（终端、传感器、摄像头）监控与通信对接（支持MQTT/TCP/IP/HTTP协议）  
- 回收订单、预约订单的全流程处理  
- 站点信息管理与设备状态实时同步  
- 告警推送与异常处理  
- 数据统计与报表生成  

提供标准化RESTful API，支持与前端管理平台、微信小程序及IoT设备的无缝对接，通过统一响应格式与接口规范保证交互一致性，同时集成数据加密、SQL注入防护等安全机制，确保系统稳定性与数据安全性。  

