<img src="https://foruda.gitee.com/images/1679673773341074847/178e8451_1766278.png" width="50%" height="50%">
<div style="height: 10px; clear: both;"></div>

- - -
## 平台简介

[![码云Gitee](https://gitee.com/dromara/RuoYi-Vue-Plus/badge/star.svg?theme=blue)](https://gitee.com/dromara/RuoYi-Vue-Plus)
[![GitHub](https://img.shields.io/github/stars/dromara/RuoYi-Vue-Plus.svg?style=social&label=Stars)](https://github.com/dromara/RuoYi-Vue-Plus)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](https://gitee.com/dromara/RuoYi-Vue-Plus/blob/master/LICENSE)
[![使用IntelliJ IDEA开发维护](https://img.shields.io/badge/IntelliJ%20IDEA-提供支持-blue.svg)](https://www.jetbrains.com/?from=RuoYi-Vue-Plus)
<br>
[![RuoYi-Vue-Plus](https://img.shields.io/badge/RuoYi_Vue_Plus-5.1.0-success.svg)](https://gitee.com/dromara/RuoYi-Vue-Plus)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7.9-blue.svg)]()
[![JDK-8](https://img.shields.io/badge/JDK-8-green.svg)]()

> silver-boot是参考ruoyi-vue-plus重新搭建的低代码服务平台，在原系统的基础上做了模块化和组件化重构，修复了原系统在使用上的不便性。

> 项目代码、文档 均开源免费可商用 遵循开源协议在项目中保留开源协议文件即可

> 为兴趣而开源 为学习而开源 为技术给大家带来便捷而开源

> 系统演示: 

> 前端项目地址: 

> 文档地址: 

## 快速开始（JDK 8 基线）

### 环境要求

- JDK 8：源码编译级别为 `source/target=8`，已移除 Java 9+ 语法（`switch` 表达式、`List.of`、`String.repeat`、`@Serial`）与 Jakarta API
- Maven 3.6+
- MySQL 5.7+ / 8.0、Redis 5+

### 初始化数据库

```bash
mysql -u root -p < sql/init-mysql.sql
```

Flowable 的 `ACT_*` 表由引擎在首次启动时根据配置自动创建，无需手动导入。

### 构建与运行

```bash
# 构建全部模块
mvn clean install -DskipTests

# 本地运行（默认 local 环境，端口 1080）
mvn spring-boot:run -pl silver-admin

# 按环境打包：local / dev / test / prod
mvn clean package -P prod -DskipTests
```

### 核心功能

- **系统管理**：用户、角色、菜单、部门、岗位、字典、参数、序列号、租户、客户端、操作/登录日志
- **异步任务**：`@Async` 业务线程池（`thread-pool.enabled=true`）+ Quartz 定时任务（默认内存 JobStore，可切换 JDBC）
- **流程管理**：Flowable 6.7.2 引擎，提供模型部署、流程发起、待办查询、任务办理、流程终止与状态查询

## 软件架构图

## 如何参与贡献

### 其他

## 加群与捐献
>


## 捐献作者
作者为兼职做开源,平时还需要工作,如果帮到了您可以请作者吃个盒饭  

## 演示图例