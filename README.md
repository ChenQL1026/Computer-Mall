# 电脑商城（Computer Mall）

一个基于 Spring Boot 的前后端不分离电商系统，完整实现用户、商品、购物车、订单、收藏、收货地址等核心业务链路，并集成支付宝沙箱模拟在线支付全过程。

## 项目简介

本项目为电商学习项目，采用前后端不分离架构（Bootstrap + jQuery 静态页面 + REST 接口）。后端使用 Spring Boot + MyBatis + MySQL，分层清晰（Controller → Service → Mapper），并集成了图形验证码、MD5 加盐加密、AOP 耗时统计、统一异常处理等工程能力。

## 技术栈

| 类别 | 技术 |
|---|---|
| 后端框架 | Spring Boot 2.7.0 |
| 持久层 | MyBatis + PageHelper 分页插件 |
| 数据库 | MySQL 8.0 |
| 前端 | Bootstrap 3 + jQuery + Ajax（前后端不分离） |
| 安全 | Kaptcha 图形验证码、MD5 加盐密码加密 |
| 其他 | AspectJ（AOP）、Lombok、支付宝开放平台 SDK、Maven |

## 功能清单

- **用户模块**：注册、登录、图形验证码、个人信息修改、头像上传、重置密码、退出登录
- **商品模块**：热销商品、最新商品、商品详情、分页 + 关键字模糊搜索
- **购物车模块**：加入购物车、列表展示、修改数量、批量查询、删除
- **订单模块**：创建订单（主订单 + 明细）、订单状态流转、支付宝沙箱支付
- **收藏模块**：收藏分页展示、加入 / 取消收藏、收藏转购物车
- **地址模块**：增删改查、默认地址、省市区三级联动
- **通用能力**：登录拦截器、AOP 业务耗时统计、统一异常处理与统一响应结构

## 目录结构

```
computerstore
├── docs/
│   └── 新增模块实现说明.md        # 验证码 / 收藏 / 支付宝 三个模块的实现说明
├── src/main/java/top/year21/computerstore/
│   ├── ComputerstoreApplication.java   # 启动类（@MapperScan）
│   ├── controller/                     # 控制层（含 AliPayController 等）
│   ├── service/                        # 业务层接口 + impl 实现
│   ├── mapper/                         # MyBatis 持久层接口
│   ├── entity/                         # 实体类（对应数据表）
│   ├── vo/                             # 视图对象（多表联查结果）
│   ├── config/                         # 配置类（验证码、支付宝、拦截器）
│   ├── aop/                            # AOP 切面（业务耗时统计）
│   ├── interceptor/                    # 登录拦截器
│   └── utils/                          # 工具类（MD5 加密、统一响应）
├── src/main/resources/
│   ├── application.yml                 # 主配置（数据源 / MyBatis / 分页 / 文件上传）
│   ├── mybatis/mapper/                 # MyBatis XML 映射文件
│   └── static/                         # 前端静态页面、JS、CSS
├── database.sql                         # 数据库初始化脚本（建库 + 建表 + 种子数据）
└── pom.xml
```

## 快速开始

### 环境要求

- JDK 8 或 17（Spring Boot 2.7 支持范围）
- Maven 3.6+
- MySQL 8.0（需已启动）

### 1. 初始化数据库

编辑 `src/main/resources/application.yml`，将数据源账号密码改为你本机 MySQL 的实际账号：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/computer_store?characterEncoding=utf8&useSSL=false&serverTimezone=UTC&rewriteBatchedStatements=true&allowPublicKeyRetrieval=true
    username: root
    password: 你的密码
```

然后执行初始化脚本（会创建 `computer_store` 库、8 张表及商品 / 省市区等种子数据）：

```bash
mysql -u root -p < database.sql
```

### 2. 启动项目

使用 IDEA 直接运行 `ComputerstoreApplication`，或命令行：

```bash
mvn spring-boot:run
```

### 3. 访问

浏览器打开 <http://localhost:8080/web/index.html>（建议使用 PC 端，项目尚未适配移动端）。

## 数据库表

| 表名 | 说明 |
|---|---|
| `t_user` | 用户表 |
| `t_address` | 收货地址表 |
| `t_dict_district` | 省市区行政代码表 |
| `t_product` / `t_product_category` | 商品表 / 商品分类表 |
| `t_cart` | 购物车表 |
| `t_order` / `t_order_item` | 订单表 / 订单明细表 |
| `t_favorites` | 收藏表 |

## 模块实现说明

验证码、收藏、支付宝支付三个模块的详细实现原理与代码位置，见 [docs/新增模块实现说明.md](docs/新增模块实现说明.md)。

## 关于支付宝沙箱

- 支付宝沙箱支付需要你本人在[支付宝开放平台](https://open.alipay.com/)申请沙箱应用，将 `AlipayConfig.java` 中的 `appId`、应用私钥、支付宝公钥替换为你自己的。
- 本地开发时支付宝无法回调到 `127.0.0.1`，需要使用 natapp 等内网穿透工具获取公网地址，并同步修改 `AlipayConfig` 中的同步 / 异步回调地址。

## License

MIT
