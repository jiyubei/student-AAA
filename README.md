# 学生成绩管理系统

JavaEE8（`javax.servlet.*`）实现的成绩维护系统，包含登录、成绩查询、录入、修改留痕与业务校验。

## 技术栈

- JavaEE8 / `javax.servlet.*`，Tomcat 9（**不使用 Jakarta EE 9+ 与 Tomcat 10+**）
- JDK 11、Maven 3.8+、MySQL 8
- JSP + JSTL + Servlet + JDBC

## 核心功能

- 教师登录、注销，未登录访问成绩资源会被重定向到登录页
- 按姓名/课程关键词查询成绩
- 录入成绩：校验 0～100、最多一位小数、同一学生同一课程不可重复
- 修改成绩：写入修改人与修改时间（`update_by` / `update_time`）

## 本地启动

1. 执行 `sql/score.sql` 初始化 `score_system` 库
2. `mvn clean package` 生成 `target/score-system.war`
3. 把 WAR 放入 `${TOMCAT9}/webapps`，启动 Tomcat9
4. 访问 `http://localhost:8080/score-system/login.jsp`，账号 teacher / 123456

部署细节见 [DEPLOY.md](DEPLOY.md)。

## 目录结构

```
src/com/score/entity/     Score、User 实体
src/com/score/dao/        ScoreDao、UserDao
src/com/score/service/    ScoreService（业务校验）
src/com/score/web/        LoginServlet、ScoreServlet、AddScoreServlet、UpdateScoreServlet、EncodingFilter、AuthFilter
src/com/score/util/       DBUtil
src/com/score/exception/  BusinessException
WebContent/           JSP 页面、css、WEB-INF/web.xml
sql/score.sql         建库建表脚本与测试数据
```

## 配对部署验证

本项目由搭档**陈文可**独立部署验证（实验七双向部署确认）：

- 环境：Windows 11 + JDK 11 + Tomcat 9.0.x + MySQL 8
- 步骤：`git clone` → `mvn clean package` → 执行 `sql/score.sql` → WAR 放入 `webapps` → 启动 Tomcat
- 结果：登录页、成绩列表、录入与修改功能均正常；导入 SQL 时若出现中文注释乱码，需加 `--default-character-set=utf8mb4`
- 反馈：DEPLOY.md 已补入字符集参数、上下文路径（`/score-system`，由 WAR 文件名决定）与 8080 端口占用三条排查说明

同一流程在本机（Windows 11 + Tomcat 9.0.99 + MySQL 8.4）复现通过，访问 `http://localhost:8080/score-system/login.jsp`。
