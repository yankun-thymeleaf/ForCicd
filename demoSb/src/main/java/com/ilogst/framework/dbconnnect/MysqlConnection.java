package com.ilogst.framework.dbconnnect;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MysqlConnection {

//    /**
//     *
//     * @return count
//     */
//    public int getSysPostCount() {
//        try (Connection conn = getMysqlconnect();
//             Statement stmt = conn.createStatement()) {
//
//            String sql = "SELECT count(1) from mysql.sys_post";
//            try (ResultSet rs = stmt.executeQuery(sql)) {
//                if (rs.next()) {
//                    return rs.getInt(1);
//                }
//            }
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//        return 0;
//    }

    /**
     *
     * @return connection
     * @throws SQLException exception
     */
    public Connection getConnect() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/mysql";
        String user = "root";
        String password = "123456";

//        if (url == null || user == null || password == null) {
//            throw new SQLException("Set MYSQL_URL, MYSQL_USER, and MYSQL_PASSWORD.");
//        }

        return DriverManager.getConnection(url, user, password);
    }
}