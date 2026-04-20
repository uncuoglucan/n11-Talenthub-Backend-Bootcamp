package com.n11bootcamp.homework1.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class SQLiteUtil {

    private static final String URL = "jdbc:sqlite:payments.db";

    // bağlantı al
    public static Connection connect() throws Exception {
        return DriverManager.getConnection(URL);
    }

    // tablo oluştur (ilk çalışmada çağır)
    public static void init() {
        String sql = "CREATE TABLE IF NOT EXISTS payments (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "method TEXT," +
                "amount REAL" +
                ");";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void saveToDb(String method, double amount) {
        String sql = "INSERT INTO payments(method, amount) VALUES(?,?)";

        try (Connection conn = SQLiteUtil.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, method);
            pstmt.setDouble(2, amount);

            pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }



}