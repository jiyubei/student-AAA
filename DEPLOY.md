# 部署说明

## 1. 环境前提

- JDK 11
- Maven 3.8+
- Tomcat 9.x（**不能使用 Tomcat 10+，否则 javax.servlet 类找不到**）
- MySQL 8.0+，字符集 utf8mb4

## 2. 构建

```bash
git clone <仓库地址>
cd student-AAA
mvn clean package
```

产物：`target/score-system.war`

## 3. 数据库初始化

```bash
mysql -uroot -p --default-character-set=utf8mb4 < sql/score.sql
```

脚本内含 `CREATE DATABASE IF NOT EXISTS score_system`，会自动建库、建表、写入 4 条测试数据与 1 个登录账号。

## 4. 启动

```bash
cp target/score-system.war $TOMCAT9/webapps/
$TOMCAT9/bin/startup.sh
```

连接参数可用 JVM 参数覆盖：`-Ddb.url=... -Ddb.user=root -Ddb.pwd=...`

## 5. 验证

访问 `http://localhost:8080/score-system/login.jsp`，用 teacher / 123456 登录，应看到 4 条成绩记录。

## 6. 常见问题

- **8080 被占用**：改 `conf/server.xml` 的 Connector 端口，或用 `netstat -ano | findstr :8080` 找到进程
- **ClassNotFoundException: javax.servlet.***：用了 Tomcat 10+，换回 Tomcat 9
- **401/无法访问成绩页**：未登录被过滤器拦截，先访问 login.jsp
- **数据库连接失败**：确认 MySQL 已启动、库名与账号密码与 `DBUtil` 默认值一致
- **中文乱码**：导入脚本时加 `--default-character-set=utf8mb4`
- **访问路径不对**：上下文由 war 文件名决定，本项目为 `/score-system`
