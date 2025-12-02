package com.example.lab5_nguyenxuanhai;

import android.os.StrictMode;
import android.util.Log;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseHelper {

    private static final String IP = "10.0.2.2"; 
    private static final String PORT = "60858";
    private static final String DATABASE = "lab5";
    private static final String USERNAME = "sa";
    private static final String PASSWORD = "1107";
    private static final String INSTANCE = "TEST1";

    public Connection connection;

    public Connection getConnection() {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        
        try {

            String connectionUrl = "jdbc:jtds:sqlserver://" + IP + ":" + PORT + "/" + DATABASE 
                    + ";user=" + USERNAME + ";password=" + PASSWORD + ";";
            
            Class.forName("net.sourceforge.jtds.jdbc.Driver");
            connection = DriverManager.getConnection(connectionUrl);
            Log.d("Connection", "Thành công");
        } catch (Exception e) {
            Log.e("Connection", "Lỗi: " + e.getMessage());
            connection = null;
        }
        return connection;
    }

    public String registerUser(String email, String password) {
        Connection conn = getConnection();
        if (conn == null) return "Connection failed";

        try {
            String query = "INSERT INTO Users (email, password) VALUES (?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, email);
            stmt.setString(2, password);
            stmt.executeUpdate();
            return null; // Success
        } catch (SQLException e) {
            Log.e("Register", "Error: " + e.getMessage());
            return e.getMessage(); // Return error message
        }
    }

    public boolean checkLogin(String email, String password) {
        Connection conn = getConnection();
        if (conn == null) return false;

        try {
            String query = "SELECT * FROM Users WHERE email = ? AND password = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, email);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            Log.e("Login", "Error: " + e.getMessage());
            return false;
        }
    }
}
