package com.saam.desktop.database;

import com.saam.desktop.model.User;
import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

public class Database {


    public static Connection connectDb()
    {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3307/desktop";
            String user = "root";
            String pass = "root002";
            return DriverManager.getConnection(url, user, pass);


        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }


    public static boolean createTable(String tableName, String[] tableFields) {
        StringBuilder sql = new StringBuilder("CREATE TABLE IF NOT EXISTS " + tableName + " (");

        for (int i = 0; i < tableFields.length; i++) {
            sql.append(tableFields[i]);
            if (i < tableFields.length - 1) {
                sql.append(", ");
            }
        }
        sql.append(");");

        try (Connection conn = Database.connectDb();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql.toString());
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    //===authe user
    public static boolean authenticateUser(String email, String password) {
        String sql = "SELECT password FROM users WHERE email = ?";

        try (Connection conn = Database.connectDb();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String storedPassword = rs.getString("password");
                return password.equals(storedPassword);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


    ///
    public static ObservableList<User> getUsers() {
        ObservableList<User> users = FXCollections.observableArrayList();
        String sql = "SELECT * FROM users";

        try {
            Connection conn = Database.connectDb();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setRole(rs.getString("role"));
                user.setAddress(rs.getString("address"));
                user.setStatus(rs.getBoolean("status"));
                users.add(user);
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        return users;
    }








}
