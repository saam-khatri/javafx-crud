
package com.saam.desktop.repo;

import com.saam.desktop.database.Database;
import com.saam.desktop.model.User;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class UseRepo {

    private Connection connection;
    public static boolean insertUser(User user) {
        String sql = "INSERT INTO users (name, email, password, role, address, dob, status, image) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Database.connectDb();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, user.getName());
            stmt.setString(2, user.getEmail());
            stmt.setString(3, user.getPassword());
            stmt.setString(4, user.getRole());
            stmt.setString(5, user.getAddress());
            stmt.setDate(6, Date.valueOf(user.getDob()));
            stmt.setBoolean(7, user.isStatus());
            stmt.setString(8, user.getImage());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

//    get all users
public List<User> getAllUsers() {
    List<User> users = new ArrayList<>();

    String sql = "SELECT * FROM users";

    try (Connection conn = Database.connectDb();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            User user = new User();
            user.setId(rs.getInt("id"));
            user.setName(rs.getString("name"));
            user.setEmail(rs.getString("email"));
            user.setPassword(rs.getString("password"));
            user.setRole(rs.getString("role"));
            Date dobDate = rs.getDate("dob");
            if (dobDate != null) {
                user.setDob(dobDate.toLocalDate());
            } else {
                user.setDob(LocalDate.of(2025, 8, 12)); // default fallback
            }

//            user.setDob(rs.getDate("dob").toLocalDate());
            user.setAddress(rs.getString("address"));
            user.setStatus(rs.getBoolean("status")); // ✅ Add this line
            user.setImage(rs.getString("image"));

            users.add(user);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return users;
}

    public void updateUser(User user) {
        String sql = "UPDATE users SET name = ?, email = ?, role = ?, address = ? WHERE id = ?";
        try (Connection conn = Database.connectDb();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, user.getName());
            stmt.setString(2, user.getEmail());
            stmt.setString(3, user.getRole());
            stmt.setString(4, user.getAddress());
            stmt.setInt(5, user.getId());

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void deleteUserById(int id) {
        String sql = "DELETE FROM users WHERE id = ?";
        try (Connection conn = Database.connectDb();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void updateUserStatus(int userId, boolean status) {
        String sql = "UPDATE users SET status = ? WHERE id = ?";

        try (Connection conn = Database.connectDb();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setBoolean(1, status);
            stmt.setInt(2, userId);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected == 0) {
                System.out.println("No user found with ID: " + userId);
            }

        } catch (SQLException e) {
            System.err.println("Error updating user status: " + e.getMessage());
            e.printStackTrace();
        }
    }






}


