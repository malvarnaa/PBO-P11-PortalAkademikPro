
package dao;

import config.KoneksiDB;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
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

    public void register(String username, String password,
                         String namaLengkap, String role)
                         throws SQLException {

        String sql = "INSERT INTO tb_users "
                   + "(username, password, nama_lengkap, role) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, namaLengkap);
            ps.setString(4, role);

            ps.executeUpdate();
        }
    }

    // Mengambil seluruh data akun
    public List<UserSession> getAllUsers() throws SQLException {

        List<UserSession> list = new ArrayList<>();

        String sql = "SELECT username, nama_lengkap, role "
                   + "FROM tb_users "
                   + "ORDER BY username ASC";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new UserSession(
                    rs.getString("username"),
                    rs.getString("nama_lengkap"),
                    rs.getString("role")
                ));
            }
        }

        return list;
    }
}
