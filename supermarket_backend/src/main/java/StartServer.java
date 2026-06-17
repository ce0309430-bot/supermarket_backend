import org.apache.catalina.Context;
import org.apache.catalina.startup.Tomcat;
import utils.DBUtils; // 确保导包正确
import com.google.gson.Gson; // 利用我们引入的 Gson 包快速生成 JSON
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.File;
import java.sql.*;
import java.util.*;

public class StartServer {
    public static void main(String[] args) throws Exception {
        Tomcat tomcat = new Tomcat();
        tomcat.setPort(8080);

        String webappDirLocation = "src/main/webapp";
        Context context = tomcat.addWebapp("", new File(webappDirLocation).getAbsolutePath());

        // 绑定真实的后端数据库查询接口
        HttpServlet dbGoodsServlet = new HttpServlet() {
            @Override
            protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
                resp.setContentType("application/json;charset=UTF-8");
                resp.getWriter().write(fetchGoodsFromDB());
            }
        };

        tomcat.addServlet("", "dbGoodsServlet", dbGoodsServlet);
        context.addServletMappingDecoded("/goods/getAll", "dbGoodsServlet");

        tomcat.start();
        System.out.println("🚀 数据库联调成功！请访问: http://localhost:8080/goods/getAll");
        tomcat.getServer().await();
    }

    // 🧱 核心逻辑：从数据库查数据并转成 JSON
    private static String fetchGoodsFromDB() {
        List<Map<String, Object>> list = new ArrayList<>();
        Connection conn = DBUtils.getConnection();
        try {
            // 假设你的表名是 goods，如果不对请改这里
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM goods");
            ResultSetMetaData md = rs.getMetaData();
            int num = md.getColumnCount();
            while (rs.next()) {
                Map<String, Object> map = new HashMap<>();
                for (int i = 1; i <= num; i++) map.put(md.getColumnName(i), rs.getObject(i));
                list.add(map);
            }
            DBUtils.close(rs, stmt, conn);
        } catch (SQLException e) { e.printStackTrace(); }
        return new Gson().toJson(list); // 使用 Gson 自动转 JSON
    }
}
