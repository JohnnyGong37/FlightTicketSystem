# FlightTicketSystem - 机票系统后端API文档

## 项目概述

FlightTicketSystem 是一个基于 Spring Boot 3.4.12 开发的机票系统后端服务，使用 Java 21 构建。该项目提供了用户管理相关的 RESTful API 接口。

## 技术栈

- **框架**: Spring Boot 3.4.12
- **Java版本**: Java 21
- **数据库**: MySQL 8.0.18
- **ORM框架**: MyBatis 3.0.5
- **构建工具**: Maven

## 项目结构

```
src/main/java/com/example/flightticketsystem/
├── controller/          # 控制器层
│   ├── UserController.java   # 用户管理接口
│   └── WebController.java     # 基础Web接口
├── entity/             # 实体类
│   └── User.java              # 用户实体
├── service/            # 服务层
│   └── UserService.java       # 用户服务
├── mapper/             # 数据访问层
│   └── UserMapper.java        # 用户数据映射
├── common/             # 通用类
│   └── Result.java            # 统一响应结果
└── FlightTicketSystemApplication.java  # 启动类
```

## 数据库设计

### 用户表 (user)

| 字段名 | 类型 | 约束 | 描述 |
|--------|------|------|------|
| id | varchar(50) | PRIMARY KEY | 用户ID（邮箱格式） |
| password | varchar(45) | NOT NULL | 用户密码 |

## API接口文档

### 基础信息

- **基础URL**: `http://localhost:8080`
- **响应格式**: JSON
- **字符编码**: UTF-8

### 通用响应格式

所有接口返回统一的响应格式：

```json
{
  "code": "200",
  "msg": "请求成功",
  "data": {}
}
```

**响应状态码说明：**
- `200`: 请求成功
- `500`: 系统错误

---

### 1. 用户管理接口

#### 1.1 注册用户

- **接口地址**: `POST /user/addUser`
- **功能描述**: 创建新用户
- **请求参数**:

```json
{
  "id": "user@example.com",
  "password": "password123"
}
```

**参数说明：**
- `id` (String, 必填): 用户ID，通常为邮箱格式
- `password` (String, 必填): 用户密码

- **响应示例**:

```json
{
  "code": "200",
  "msg": "请求成功",
  "data": null
}
```

#### 1.2 修改密码

- **接口地址**: `PUT /user/updateById`
- **功能描述**: 更新用户密码
- **请求参数**:

```json
{
  "id": "user@example.com",
  "password": "newpassword123"
}
```

**参数说明：**
- `id` (String, 必填): 用户ID
- `password` (String, 必填): 新密码

- **响应示例**:

```json
{
  "code": "200",
  "msg": "请求成功",
  "data": null
}
```

#### 1.3 删除用户

- **接口地址**: `DELETE /user/deleteById/{id}`
- **功能描述**: 根据用户ID删除用户
- **路径参数**:
- `id` (String, 必填): 要删除的用户ID

- **响应示例**:

```json
{
  "code": "200",
  "msg": "请求成功",
  "data": null
}
```

#### 1.4 查询所有用户

- **接口地址**: `GET /user/selectAll`
- **功能描述**: 获取所有用户信息
- **请求参数**: 无

- **响应示例**:

```json
{
  "code": "200",
  "msg": "请求成功",
  "data": [
    {
      "id": "123@163.com",
      "password": "123"
    },
    {
      "id": "123@qq.com",
      "password": "123"
    }
  ]
}
```

#### 1.5 根据ID查询用户

- **接口地址**: `GET /user/selectById/{id}`
- **功能描述**: 根据用户ID查询用户信息
- **路径参数**:
- `id` (String, 必填): 用户ID

- **响应示例**:

```json
{
  "code": "200",
  "msg": "请求成功",
  "data": {
    "id": "123@163.com",
    "password": "123"
  }
}
```

---

### 2. 基础Web接口

#### 2.1 Hello World

- **接口地址**: `GET /hello`
- **功能描述**: 系统健康检查接口
- **请求参数**: 无

- **响应示例**:

```json
{
  "code": "200",
  "msg": "请求成功",
  "data": "helloworld"
}
```

## 环境配置

### 数据库配置

1. 创建数据库：`flight`
2. 执行 `flight.sql` 文件创建表结构
3. 配置 `application.properties` 或 `application.yml` 连接数据库

### 示例数据

系统预置了以下测试用户：
- `123@163.com` / `123`
- `123@qq.com` / `123`
- `789@qq.com` / `789`

## 运行说明

### 启动项目

```bash
# 使用Maven启动
mvn spring-boot:run

# 或者打包后运行
mvn clean package
java -jar target/FlightTicketSystem-0.0.1-SNAPSHOT.jar
```

### 默认端口

- **服务端口**: 8080

## 接口测试示例

### 使用curl测试

```bash
# 健康检查
curl -X GET http://localhost:8080/hello

# 注册用户
curl -X POST http://localhost:8080/user/addUser \
  -H "Content-Type: application/json" \
  -d '{"id":"test@example.com","password":"test123"}'

# 查询所有用户
curl -X GET http://localhost:8080/user/selectAll

# 根据ID查询用户
curl -X GET http://localhost:8080/user/selectById/test@example.com

# 更新用户密码
curl -X PUT http://localhost:8080/user/updateById \
  -H "Content-Type: application/json" \
  -d '{"id":"test@example.com","password":"newpassword"}'

# 删除用户
curl -X DELETE http://localhost:8080/user/deleteById/test@example.com
```

## 注意事项

1. 用户ID作为主键，必须唯一
2. 密码字段目前为明文存储，生产环境建议加密处理
3. 接口未添加身份验证和权限控制
4. 建议在生产环境中添加参数验证和异常处理

## 开发团队

- 项目名称: FlightTicketSystem
- 版本: 0.0.1-SNAPSHOT
- 开发框架: Spring Boot
