package storage;

import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;

public class TestJDBC {
    public static void main(String[] args) {
        Connection conn =DatabaseConnection.getConnection();
        if (conn != null){
            System.out.println("ket noi thanh cong JDBC!");
        }else {
            System.out.println("ket noi that bai");
        }
    }
}
