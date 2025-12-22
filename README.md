# FlightTicketSystem 后端API文档

## 服务器信息
- 本地地址：http://localhost:8888
- 所有数据类型：application/json

## 返回格式
```json
{
  "code": "200",     // 状态码：200成功，500错误
  "msg": "请求成功",  // 消息
  "data": {}         // 数据
}
```

---

## 用户端接口

### 1. 用户注册
- **接口：** POST `/user/addUser`
- **描述：** 用户注册新账号
- **请求参数：**
```json
{
  "id": "user@example.com",    // 用户邮箱（作为用户ID）
  "password": "password123"    // 用户密码
}
```
- **返回示例：**
```json
{
  "code": "200",
  "msg": "请求成功",
  "data": null
}
```
- **错误返回：**
```json
{
  "code": "500",
  "msg": "系统错误",
  "data": "该用户已注册!"
}
```

### 2. 用户登录
- **接口：** GET `/user/login`
- **描述：** 用户登录验证
- **请求参数：**
```json
{
  "id": "user@example.com",    // 用户邮箱
  "password": "password123"    // 用户密码
}
```
- **返回示例：**
```json
{
  "code": "200",
  "msg": "请求成功",
  "data": {
    "id": "user@example.com",
    "password": "password123"
  }
}
```
- **错误返回：**
```json
{
  "code": "500",
  "msg": "系统错误",
  "data": "账号或密码不正确!"
}
```

### 3. 修改密码
- **接口：** PUT `/user/updateById`
- **描述：** 修改用户密码
- **请求参数：**
```json
{
  "id": "user@example.com",    // 用户邮箱
  "password": "newpassword123" // 新密码
}
```
- **返回示例：**
```json
{
  "code": "200",
  "msg": "请求成功",
  "data": null
}
```

---

## 航班管理接口

### 4. 航班查询
- **接口：** GET `/ticket/search`
- **描述：** 根据条件查询航班
- **请求参数：**
```
?departureLocation=北京&arrivalLocation=上海&departureDate=2025-12-25
```
- **参数说明：**
  - `departureLocation` (String) - 出发地
  - `arrivalLocation` (String) - 目的地  
  - `departureDate` (String) - 出发日期 (YYYY-MM-DD格式)
- **返回示例：**
```json
{
  "code": "200",
  "msg": "请求成功",
  "data": [
    {
      "flightNumber": "CA1234",
      "departureLocation": "北京",
      "arrivalLocation": "上海",
      "departureDate": "2025-12-25",
      "departureTime": "08:00",
      "arrivalDate": "2025-12-25",
      "arrivalTime": "10:30",
      "price": 1200,
      "remainingSeats": 50
    }
  ]
}
```
- **错误返回：**
```json
{
  "code": "500",
  "msg": "系统错误",
  "data": "未查询到符合条件的机票!"
}
```

### 5. 购买机票
- **接口：** POST `/ticket/buy/{flightNumber}`
- **描述：** 购买指定航班机票
- **路径参数：** `flightNumber` - 航班号
- **请求参数：**
```
?userId=user@example.com
```
- **参数说明：**
  - `userId` (String) - 用户邮箱
- **业务逻辑：**
  - 系统会检查航班余票数量
  - 如果余票不足，会返回错误信息
  - 购票成功后会自动减少余票数量
- **返回示例：**
```json
{
  "code": "200",
  "msg": "请求成功",
  "data": {
    "id": "O1766045961891",
    "userId": "user@example.com",
    "flightNumber": "CA1234",
    "departureDate": "2025-12-25",
    "departureTime": "08:00",
    "departureLocation": "北京",
    "arrivalLocation": "上海",
    "orderTime": "2025-12-21T10:30:00",
    "status": "已预订"
  }
}
```
- **错误返回（余票不足）：**
```json
{
  "code": "500",
  "msg": "系统错误",
  "data": "该航班余票已售罄，无法订票"
}
```

### 6. 取消订单
- **接口：** DELETE `/ticket/cancel/{orderId}`
- **描述：** 取消机票订单
- **路径参数：** `orderId` - 订单ID
- **返回示例：**
```json
{
  "code": "200",
  "msg": "请求成功",
  "data": "取消成功"
}
```

---

## 管理员接口

### 7. 管理员登录
- **接口：** POST `/admin/login`
- **描述：** 管理员登录验证
- **请求参数：**
```json
{
  "id": "admin",           // 管理员ID
  "password": "admin123"   // 管理员密码
}
```
- **返回示例：**
```json
{
  "code": "200",
  "msg": "请求成功",
  "data": {
    "id": "admin",
    "password": "admin123"
  }
}
```
- **错误返回：**
```json
{
  "code": "500",
  "msg": "系统错误",
  "data": "账号或密码不正确!"
}
```

### 8. 添加航班
- **接口：** POST `/admin/flight/add`
- **描述：** 管理员添加新航班
- **请求参数：**
```json
{
  "flightNumber": "CA5678",        // 航班号（必填）
  "price": 1500,                   // 票价（必填，必须大于0）
  "departureDate": "2025-12-30",   // 起飞日期（必填）
  "arrivalDate": "2025-12-30",     // 到达日期
  "departureTime": "14:00",        // 起飞时间
  "arrivalTime": "16:30",          // 到达时间
  "departureLocation": "北京",      // 起飞地点（必填）
  "arrivalLocation": "深圳",        // 到达地点（必填）
  "remainingSeats": 100             // 余票数量（可选，默认100）
}
```
- **业务逻辑：**
  - 验证所有必填字段
  - 检查航班号是否已存在
  - 如果未设置余票数量，默认设为100
- **返回示例：**
```json
{
  "code": "200",
  "msg": "请求成功",
  "data": "航班添加成功"
}
```
- **错误返回：**
```json
{
  "code": "500",
  "msg": "系统错误",
  "data": "航班号 CA5678 已存在"
}
```

### 9. 删除订单
- **接口：** DELETE `/admin/order/delete/{orderId}`
- **描述：** 管理员删除指定订单
- **路径参数：** `orderId` - 订单ID
- **业务逻辑：**
  - 检查订单是否存在
  - 如果订单状态为"已预订"，自动释放座位（增加余票数量）
  - 删除订单记录
- **返回示例：**
```json
{
  "code": "200",
  "msg": "请求成功",
  "data": "订单删除成功"
}
```
- **错误返回：**
```json
{
  "code": "500",
  "msg": "系统错误",
  "data": "订单 O1766045961891 不存在"
}
```

### 10. 查询所有订单
- **接口：** GET `/admin/orders/all`
- **描述：** 管理员查询显示所有订单信息
- **返回示例：**
```json
{
  "code": "200",
  "msg": "请求成功",
  "data": [
    {
      "id": "O1766045961891",
      "userId": "user@example.com",
      "flightNumber": "CA1234",
      "departureDate": "2025-12-25",
      "departureTime": "08:00",
      "departureLocation": "北京",
      "arrivalLocation": "上海",
      "orderTime": "2025-12-21T10:30:00",
      "status": "已预订"
    },
    {
      "id": "O1766045987654",
      "userId": "user2@example.com", 
      "flightNumber": "CA5678",
      "departureDate": "2025-12-30",
      "departureTime": "14:00",
      "departureLocation": "北京",
      "arrivalLocation": "深圳",
      "orderTime": "2025-12-21T11:45:00",
      "status": "已预订"
    }
  ]
}
```
- **空数据返回：**
```json
{
  "code": "200",
  "msg": "请求成功",
  "data": "暂无订单数据"
}
```
- **错误返回：**
```json
{
  "code": "500",
  "msg": "系统错误",
  "data": "查询订单失败: 数据库连接异常"
}
```

### 11. 获取所有用户
- **接口：** GET `/user/selectAll`
- **描述：** 获取所有用户信息（管理员权限）
- **返回示例：**
```json
{
  "code": "200",
  "msg": "请求成功",
  "data": [
    {
      "id": "user1@example.com",
      "password": "password1"
    },
    {
      "id": "user2@example.com", 
      "password": "password2"
    }
  ]
}
```

### 12. 根据ID查询用户
- **接口：** GET `/user/selectById/{id}`
- **描述：** 根据用户ID查询用户信息
- **路径参数：** `id` - 用户邮箱
- **返回示例：**
```json
{
  "code": "200",
  "msg": "请求成功",
  "data": {
    "id": "user@example.com",
    "password": "password123"
  }
}
```

### 13. 删除用户
- **接口：** DELETE `/user/deleteById/{id}`
- **描述：** 删除指定用户（管理员权限）
- **路径参数：** `id` - 用户邮箱
- **返回示例：**
```json
{
  "code": "200",
  "msg": "请求成功",
  "data": null
}
```

---

## 测试接口

### 14. Hello测试
- **接口：** GET `/hello`
- **描述：** 测试服务器连接
- **返回示例：**
```json
{
  "code": "200",
  "msg": "请求成功",
  "data": "helloworld"
}
```

### 15. 测试接口
- **接口：** GET `/test`
- **描述：** 测试接口（不依赖数据库）
- **返回示例：**
```json
{
  "code": "200",
  "msg": "请求成功",
  "data": "Test endpoint without database"
}
```

---

## 数据库表结构

### 用户表 (user)
- `id` VARCHAR(255) - 用户邮箱（主键）
- `password` VARCHAR(255) - 用户密码

### 航班表 (ticket)
- `flight_number` VARCHAR(255) - 航班号（主键）
- `departure_location` VARCHAR(255) - 出发地
- `arrival_location` VARCHAR(255) - 目的地
- `departure_date` DATE - 出发日期
- `departure_time` TIME - 出发时间
- `arrival_date` DATE - 到达日期
- `arrival_time` TIME - 到达时间
- `price` DECIMAL(10,2) - 价格
- `remaining_seats` INT - 余票数量

### 订单表 (orders)
- `id` VARCHAR(255) - 订单ID（主键）
- `user_id` VARCHAR(255) - 用户ID
- `flight_number` VARCHAR(255) - 航班号
- `departure_date` DATE - 出发日期
- `departure_time` TIME - 出发时间
- `departure_location` VARCHAR(255) - 出发地
- `arrival_location` VARCHAR(255) - 目的地
- `order_time` DATETIME - 下单时间
- `status` VARCHAR(50) - 订单状态

---

## 错误码说明

- **200** - 请求成功
- **500** - 系统错误（包括数据库错误、业务逻辑错误等）

---

## 技术栈

- **框架**: Spring Boot 3.4.12
- **Java版本**: Java 24
- **数据库**: MySQL 8.0
- **ORM框架**: MyBatis 3.0.5
- **构建工具**: Maven

---

## 注意事项

1. 所有接口都返回统一的JSON格式
2. 用户ID使用邮箱作为唯一标识
3. 密码在数据库中以明文存储（生产环境建议加密）
4. 接口支持跨域请求
5. 服务器端口：8888
6. 数据库名称：flight
7. 数据库连接需要配置正确的用户名和密码

---

## 快速测试

### 使用curl测试

```bash
# 健康检查
curl -X GET http://localhost:8888/hello

# 用户注册
curl -X POST http://localhost:8888/user/addUser \
  -H "Content-Type: application/json" \
  -d '{"id":"test@example.com","password":"test123"}'

# 用户登录
curl -X GET http://localhost:8888/user/login \
  -H "Content-Type: application/json" \
  -d '{"id":"test@example.com","password":"test123"}'

# 航班查询
curl -X GET "http://localhost:8888/ticket/search?departureLocation=北京&arrivalLocation=上海&departureDate=2025-12-25"

# 管理员登录
curl -X POST http://localhost:8888/admin/login \
  -H "Content-Type: application/json" \
  -d '{"id":"admin","password":"admin123"}'

# 管理员添加航班
curl -X POST http://localhost:8888/admin/flight/add \
  -H "Content-Type: application/json" \
  -d '{
    "flightNumber": "CA5678",
    "price": 1500,
    "departureDate": "2025-12-30",
    "arrivalDate": "2025-12-30",
    "departureTime": "14:00",
    "arrivalTime": "16:30",
    "departureLocation": "北京",
    "arrivalLocation": "深圳",
    "remainingSeats": 100
  }'

# 管理员删除订单
curl -X DELETE http://localhost:8888/admin/order/delete/O1766045961891

# 管理员查询所有订单
curl -X GET http://localhost:8888/admin/orders/all
```
