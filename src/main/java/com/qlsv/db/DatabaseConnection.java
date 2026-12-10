/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qlsv.db;


import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DatabaseConnection {

    // Hàm lấy kết nối tới CSDL
    public static Connection getConnection() throws Exception {
        Properties p = new Properties();
        p.load(DatabaseConnection.class.getResourceAsStream("/db.properties"));

        String url = p.getProperty("db.url");
        String user = p.getProperty("db.user");
        String pass = p.getProperty("db.pass");

        return DriverManager.getConnection(url, user, pass);
    }

    // Chạy thử kết nối
    public static void main(String[] args) {
        try {
            Connection conn = getConnection();
            System.out.println("Ket noi thanh cong!");
            conn.close();
        } catch (Exception e) {
            System.out.println("Ket noi that bai: " + e.getMessage());
        }
    }
}