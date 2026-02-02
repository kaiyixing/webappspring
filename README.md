# 商品管理系统

基于Spring Boot的商品管理系统，包含购物车功能。

## 系统要求

### Java环境
- **JRE 17** 或更高版本（Java运行环境）
- 开发环境需要：**JDK 17** 或更高版本（Java开发工具包）

### 数据库
- **MySQL 8.0** 或更高版本
- 数据库名称：`product_management`

### 构建工具（可选）
- **Maven 3.6** 或更高版本（仅在从源代码构建时需要）

## 快速开始

### 1. 数据库设置

1. 安装MySQL 8.0或更高版本
2. 创建数据库：
   ```sql
   CREATE DATABASE product_management;
   ```
3. 按以下顺序执行数据库迁移脚本：
   - `src/main/resources/db/migration/V1_0__Create_Base_Tables.sql`
   - `src/main/resources/db/migration/V1_1__Add_Price_Column.sql`
   - `src/main/resources/db/migration/V1_2__Create_Cart_Table.sql`

### 2. 配置

在JAR文件所在目录创建一个[application.yml](file:///D:/java/webspring/src/main/resources/application.yml)文件，内容如下：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/product_management?useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true&rewriteBatchedStatements=true
    username: root # 修改为您的MySQL用户名
    password: 123456 # 修改为您的MySQL密码
```

### 3. 运行应用程序

在终端中执行以下命令：

```bash
java -jar product-management-0.0.1-SNAPSHOT.jar
```

应用程序默认将在8080端口启动。

### 4. 访问应用程序

应用程序运行后，可以通过以下地址访问API：
- 基础URL：`http://localhost:8080/api`
- 商品：`http://localhost:8080/api/products`
- 用户：`http://localhost:8080/api/users`
- 评论：`http://localhost:8080/api/comments`
- 购物车：`http://localhost:8080/api/cart`

## API端点

### 商品API
- `POST /api/products` - 创建新商品
- `GET /api/products` - 获取所有商品及用户信息
- `GET /api/products/{id}` - 获取指定商品及用户信息
- `GET /api/products/user/{userId}` - 根据用户ID获取商品
- `PUT /api/products/{id}` - 更新商品
- `DELETE /api/products/{id}` - 删除商品

### 用户API
- `POST /api/users` - 创建新用户
- `GET /api/users/{id}` - 获取指定用户
- `GET /api/users` - 获取所有用户
- `PUT /api/users/{id}` - 更新用户
- `DELETE /api/users/{id}` - 删除用户

### 评论API
- `POST /api/comments` - 创建新评论
- `GET /api/comments` - 获取所有评论
- `GET /api/comments/product/{productId}` - 获取商品的评论
- `PUT /api/comments/{id}` - 更新评论
- `DELETE /api/comments/{id}` - 删除评论

### 购物车API
- `POST /api/cart` - 添加商品到购物车
- `GET /api/cart/user/{userId}` - 获取用户的购物车项目
- `GET /api/cart/user/{userId}/with-product` - 获取用户购物车项目及商品详情
- `PUT /api/cart` - 更新购物车中商品数量
- `DELETE /api/cart?userId={userId}&productId={productId}` - 从购物车中移除商品
- `DELETE /api/cart/user/{userId}` - 清空用户购物车

## 从源代码构建

如果您想从源代码构建项目：

1. 克隆或下载源代码
2. 导航到项目根目录
3. 运行以下命令：
   ```bash
   ./mvnw clean package
   ```
4. JAR文件将在`target`目录中生成

## 故障排除

1. **数据库连接错误**：确保MySQL正在运行且[application.yml](file:///D:/java/webspring/src/main/resources/application.yml)中的连接信息正确
2. **端口冲突**：如果8080端口被占用，请在[application.yml](file:///D:/java/webspring/src/main/resources/application.yml)中修改端口：
   ```yaml
   server:
     port: 8081
   ```
3. **Java版本错误**：确保安装了JRE 17或更高版本
4. **缺少依赖**：首次运行时确保网络连接正常以下载Maven依赖

## 项目结构

- `src/main/java` - Java源代码
- `src/main/resources` - 配置文件和MyBatis映射文件
- `src/main/resources/db/migration` - 数据库迁移脚本
- `target` - 编译输出和JAR文件

## 使用的技术

- Spring Boot 2.7.18
- MyBatis-Plus 3.5.9
- MySQL Connector/J
- Maven用于构建管理