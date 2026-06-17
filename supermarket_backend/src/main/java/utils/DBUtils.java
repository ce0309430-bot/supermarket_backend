package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DBUtils {
    // 1. 数据库连接四大核心参数
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3306/supermarket_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true&characterEncoding=utf-8";
    private static final String USER = "root";

    private static final String PASSWORD = "zhengce@060712";

    // 2. 静态代码块：加载并注册驱动
    static {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL 驱动加载失败，请检查 Gradle 是否刷新成功！");
            e.printStackTrace();
        }
    }

    public static Connection getConnection() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.err.println("数据库连接失败，请检查密码或 MySQL 是否在运行！");
            e.printStackTrace();
        }
        return conn;
    }
    public static void close(AutoCloseable... resources) {
        for (AutoCloseable resource : resources) {
            if (resource != null) {
                try {
                    resource.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
    // 3. 临时写一个 main 方法，直接在 IDE 里右键运行，测试能不能连通数据库！
    public static void main(String[] args) {
        Connection conn = DBUtils.getConnection();
        if (conn != null) {
            System.out.println("数据库连接成功，Java 后端和 MySQL 连接成功");
            DBUtils.close(conn);
        } else {
            System.out.println(" 连接失败，请检查密码是否填对。");
        }
    }
}