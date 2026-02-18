package com.wipro.hotel.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

    private static Connection con;

    public static Connection getDBConnection() {
        try {
            if (con == null || con.isClosed()) {

                Class.forName("oracle.jdbc.driver.OracleDriver");

                con = DriverManager.getConnection(
                        "jdbc:oracle:thin:@localhost:1521:XE",
                        "Gopikha",
                        "gopz123"   
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}
