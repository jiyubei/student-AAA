package com.score.util;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * 数据库工具类：统一管理连接参数，支持 JVM 参数 / 环境变量 / 默认值三级读取
 */
public final class DBUtil {

    private static final Properties CFG = load();

    private DBUtil() {
    }

    private static Properties load() {
        Properties p = new Properties();
        p.setProperty("url", firstNonNull(System.getProperty("db.url"), System.getenv("DB_URL"),
                "jdbc:mysql://localhost:3306/score_system?useUnicode=true&characterEncoding=utf8"
                        + "&useSSL=false&serverTimezone=Asia/Shanghai"));
        p.setProperty("user", firstNonNull(System.getProperty("db.user"), System.getenv("DB_USER"), "root"));
        p.setProperty("pwd", firstNonNull(System.getProperty("db.pwd"), System.getenv("DB_PWD"), "123456"));
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError("加载MySQL驱动失败: " + e.getMessage());
        }
        return p;
    }

    private static String firstNonNull(String... values) {
        for (String v : values) {
            if (v != null && !v.trim().isEmpty()) {
                return v;
            }
        }
        return "";
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(CFG.getProperty("url"),
                CFG.getProperty("user"), CFG.getProperty("pwd"));
    }
}
