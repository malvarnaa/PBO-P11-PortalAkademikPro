/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import config.KoneksiDB;
import java.sql.*;
import model.UserSession;

/**
 *
 * @author Asus
 */
public class AuthDAO {
    public UserSession login(String username, String password) throws SQLException {
        String sql = "SELECT username, nama_lengkap, role FROM tb_users WHERE username = ? AND password = ?";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new UserSession(
                        rs.getString("username"),
                        rs.getString("nama_lengkap"),
                        rs.getString("role")
                    );
                }
            }
        }
        return null;
    }
}
