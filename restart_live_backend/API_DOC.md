# Restart Live Backend - API 文档

## 项目简介

Restart Live Backend 是一个个人生活管理系统的后端服务，提供用户管理、任务追踪、项目管理、目标设定、财务记录等功能。

## 技术栈

- **框架**: Spring Boot 3.4.1
- **语言**: Java 23
- **数据库**: PostgreSQL
- **ORM**: MyBatis-Plus
- **认证**: JWT Token

## 基础信息

- **端口**: 11000
- **API 前缀**: `/api/v1`
- **认证方式**: JWT Token (通过 `Authorization` 请求头传递)

## 响应格式

所有接口统一返回以下格式：

```json
{
  "code": 200,
  "msg": "success",
  "data": {}
}
```

**状态码说明**:
- `200`: 成功
- `401`: Token 无效或已过期
- `500`: 服务器错误

---

## API 接口列表

### 1. 用户模块 (`/api/v1/users`)

| 接口 | 方法 | 需要认证 | 说明 |
|------|------|----------|------|
| `/login` | POST | ❌ | 用户登录 |
| `/register` | POST | ❌ | 用户注册 |
| `/info` | GET | ✅ | 获取用户信息 |
| `/updatePassword` | POST | ✅ | 修改密码 |
| `/config` | GET | ✅ | 获取用户配置 |
| `/config/icon` | POST | ✅ | 更新头像 |
| `/config/bg_img` | POST | ✅ | 更新背景图 |

#### 1.1 用户登录
```http
POST /api/v1/users/login
Content-Type: application/x-www-form-urlencoded

username=test&password=123456
```

**响应示例**:
```json
{
  "code": 200,
  "msg": "success",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "userInfo": {...}
  }
}
```

#### 1.2 用户注册
```http
POST /api/v1/users/register
Content-Type: application/x-www-form-urlencoded

username=newuser&password=123456
```

#### 1.3 获取用户信息
```http
GET /api/v1/users/info
Authorization: Bearer <token>
```

---

### 2. 任务模块 (`/api/v1/tasks`)

| 接口 | 方法 | 需要认证 | 说明 |
|------|------|----------|------|
| `/list` | GET | ✅ | 获取任务列表 |
| `/create` | POST | ✅ | 创建任务 |
| `/update` | POST | ✅ | 更新任务 |
| `/delete/{id}` | DELETE | ✅ | 删除任务 |
| `/finish/{id}` | POST | ✅ | 完成任务 |

#### 2.1 创建任务
```http
POST /api/v1/tasks/create
Authorization: Bearer <token>
Content-Type: application/json

{
  "type": 1,
  "content": "完成每日阅读",
  "remark": "阅读 30 分钟"
}
```

---

### 3. 项目模块 (`/api/v1/projects`)

| 接口 | 方法 | 需要认证 | 说明 |
|------|------|----------|------|
| `/list` | GET | ✅ | 获取项目列表 |
| `/create` | POST | ✅ | 创建项目 |
| `/update` | POST | ✅ | 更新项目 |
| `/delete/{id}` | DELETE | ✅ | 删除项目 |

---

### 4. 模块模块 (`/api/v1/modules`)

| 接口 | 方法 | 需要认证 | 说明 |
|------|------|----------|------|
| `/list` | GET | ✅ | 获取模块列表 |
| `/create` | POST | ✅ | 创建模块 |
| `/update` | POST | ✅ | 更新模块 |
| `/delete/{id}` | DELETE | ✅ | 删除模块 |

---

### 5. 人生目标模块

#### 5.1 最终目标 (`/api/v1/finalAim`)
| 接口 | 方法 | 需要认证 | 说明 |
|------|------|----------|------|
| `/get` | GET | ✅ | 获取最终目标 |
| `/update` | POST | ✅ | 更新最终目标 |

#### 5.2 人生清单 (`/api/v1/lifeList`)
| 接口 | 方法 | 需要认证 | 说明 |
|------|------|----------|------|
| `/list` | GET | ✅ | 获取人生清单 |
| `/create` | POST | ✅ | 添加清单项 |
| `/update` | POST | ✅ | 更新清单项 |
| `/delete/{id}` | DELETE | ✅ | 删除清单项 |

---

### 6. 当前状态 (`/api/v1/currentStatus`)

| 接口 | 方法 | 需要认证 | 说明 |
|------|------|----------|------|
| `/get` | GET | ✅ | 获取当前状态 |
| `/update` | POST | ✅ | 更新当前状态 |

---

### 7. 财务模块

#### 7.1 收入标签 (`/api/v1/incomeTag`)
| 接口 | 方法 | 需要认证 | 说明 |
|------|------|----------|------|
| `/list` | GET | ✅ | 获取收入标签列表 |
| `/create` | POST | ✅ | 创建收入标签 |
| `/delete/{id}` | DELETE | ✅ | 删除收入标签 |

#### 7.2 支出标签 (`/api/v1/expenditureTag`)
| 接口 | 方法 | 需要认证 | 说明 |
|------|------|----------|------|
| `/list` | GET | ✅ | 获取支出标签列表 |
| `/create` | POST | ✅ | 创建支出标签 |
| `/delete/{id}` | DELETE | ✅ | 删除支出标签 |

#### 7.3 支付记录 (`/api/v1/moneyPayRecord`)
| 接口 | 方法 | 需要认证 | 说明 |
|------|------|----------|------|
| `/list` | GET | ✅ | 获取支付记录列表 |
| `/create` | POST | ✅ | 创建支付记录 |
| `/delete/{id}` | DELETE | ✅ | 删除支付记录 |

#### 7.4 兑换记录 (`/api/v1/exchangeRecord`)
| 接口 | 方法 | 需要认证 | 说明 |
|------|------|----------|------|
| `/list` | GET | ✅ | 获取兑换记录列表 |
| `/create` | POST | ✅ | 创建兑换记录 |

---

### 8. 奖励商店 (`/api/v1/awardShop`)

| 接口 | 方法 | 需要认证 | 说明 |
|------|------|----------|------|
| `/list` | GET | ✅ | 获取商品列表 |
| `/create` | POST | ✅ | 添加商品 (管理员) |
| `/exchange/{id}` | POST | ✅ | 兑换商品 |
| `/delete/{id}` | DELETE | ✅ | 删除商品 (管理员) |

---

### 9. 审核模块

#### 9.1 审核类型 (`/api/v1/reviewType`)
| 接口 | 方法 | 需要认证 | 说明 |
|------|------|----------|------|
| `/list` | GET | ✅ | 获取审核类型列表 |

#### 9.2 审核记录 (`/api/v1/reviewRecord`)
| 接口 | 方法 | 需要认证 | 说明 |
|------|------|----------|------|
| `/list` | GET | ✅ | 获取审核记录列表 |
| `/create` | POST | ✅ | 创建审核记录 |
| `/update` | POST | ✅ | 更新审核记录 |

#### 9.3 审核评论 (`/api/v1/reviewRecordComment`)
| 接口 | 方法 | 需要认证 | 说明 |
|------|------|----------|------|
| `/list` | GET | ✅ | 获取评论列表 |
| `/create` | POST | ✅ | 添加评论 |

---

### 10. 运行时任务引擎 (`/api/v1/runtimeTask*`)

| 接口前缀 | 说明 |
|----------|------|
| `/api/v1/runtimeTask` | 运行时任务管理 |
| `/api/v1/runtimeTaskTemplate` | 任务模板管理 |
| `/api/v1/runtimeTaskEngine` | 任务引擎管理 |

---

### 11. 任务评论 (`/api/v1/tasksComment`)

| 接口 | 方法 | 需要认证 | 说明 |
|------|------|----------|------|
| `/list` | GET | ✅ | 获取任务评论列表 |
| `/create` | POST | ✅ | 添加评论 |
| `/delete/{id}` | DELETE | ✅ | 删除评论 |

---

### 12. 任务索引 (`/api/v1/tasksIndex`)

| 接口 | 方法 | 需要认证 | 说明 |
|------|------|----------|------|
| `/list` | GET | ✅ | 获取任务索引 |
| `/create` | POST | ✅ | 创建任务索引 |

---

### 13. 系统配置 (`/api/v1/config`)

| 接口 | 方法 | 需要认证 | 说明 |
|------|------|----------|------|
| `/get` | GET | ✅ | 获取系统配置 |
| `/update` | POST | ✅ | 更新系统配置 |

---

### 14. 文件管理 (`/api/v1/file`)

| 接口 | 方法 | 需要认证 | 说明 |
|------|------|----------|------|
| `/upload` | POST | ✅ | 上传文件 (最大 1GB) |

**上传示例**:
```http
POST /api/v1/file/upload
Authorization: Bearer <token>
Content-Type: multipart/form-data

file=<binary_data>
```

---

## 数据模型

### Users (用户)
| 字段 | 类型 | 说明 |
|------|------|------|
| id | Integer | 用户 ID |
| username | String | 用户名 |
| money | BigDecimal | 金钱 |
| stars | BigDecimal | 星星数 |
| level | Integer | 等级 |
| experience | Long | 经验值 |
| avatar | String | 头像 URL |

### Tasks (任务)
| 字段 | 类型 | 说明 |
|------|------|------|
| id | Integer | 任务 ID |
| userId | Integer | 用户 ID |
| type | Short | 任务类型 |
| content | String | 任务内容 |
| isFinished | Boolean | 是否完成 |
| starts | BigDecimal | 星级评分 |
| experience | Integer | 经验值奖励 |

### Projects (项目)
| 字段 | 类型 | 说明 |
|------|------|------|
| id | Integer | 项目 ID |
| userId | Integer | 用户 ID |
| name | String | 项目名称 |
| description | String | 项目描述 |
| isFinished | Boolean | 是否完成 |

---

## 错误码说明

| 错误码 | 说明 |
|--------|------|
| 1 | 用户未找到 |
| 2 | 密码错误 |
| 10 | 用户名已存在 |
| 12 | 注册失败 |
| 100 | 修改密码成功 |
| 101 | 用户名错误 |
| 102 | 修改密码失败 |
| 110 | 文件格式错误 |
| 111 | 文件大小超限 |
| 401 | Token 无效 |
| 500 | 服务器错误 |

---

## 开发指南

### 添加新接口

1. 在 `controller` 目录创建 Controller 类
2. 在 `service` 目录创建 Service 接口和实现
3. 在 `mapper` 目录创建 Mapper 接口
4. 在 `model` 目录创建实体类 (如需要)
5. 在 `domain/dto` 和 `domain/vo` 创建数据传输对象

### 认证跳过

使用 `@SkipTokenValidation` 注解标记不需要 Token 验证的接口:

```java
@PostMapping("/login")
@SkipTokenValidation
public ResponseVo login(...) {
    // ...
}
```

---

## 版本历史

- **v1.0.0** (2025-02): 初始版本，完成核心功能开发
