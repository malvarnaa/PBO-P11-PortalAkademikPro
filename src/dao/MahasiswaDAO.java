/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import config.KoneksiDB;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Mahasiswa;
import model.Prodi;


/**
 *
 * @author Asus
 */
public class MahasiswaDAO {
    public List<Prodi> getAllProdi() throws SQLException {
        List<Prodi> list = new ArrayList<>();
        String sql = "SELECT kode_prodi, nama_prodi FROM tb_prodi ORDER BY kode_prodi ASC";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Prodi(rs.getString("kode_prodi"), rs.getString("nama_prodi")));
            }
        }
        return list;
    }
    
    //public List<Mahasiswa> searchJoin(String keyword, String filterProdi)
    //        throws SQLException {
    //
    //    List<Mahasiswa> list = new ArrayList<>();
    //
    //    String kataKunci = (keyword == null) ? "" : keyword.trim();
    //    String filter = (filterProdi == null) ? "" : filterProdi;
    //
    //    String sql = "SELECT m.nim, m.nama, m.kode_prodi, "
    //               + "p.nama_prodi, m.angkatan "
    //               + "FROM tb_mahasiswa m "
    //               + "INNER JOIN tb_prodi p "
    //               + "ON m.kode_prodi = p.kode_prodi "
    //               + "WHERE (? = '' OR p.nama_prodi = ?) "
    //               + "AND (m.nim LIKE ? OR m.nama LIKE ? "
    //               + "OR p.nama_prodi LIKE ?) "
    //               + "ORDER BY m.nim ASC";
    //
    //    String pola = "%" + kataKunci + "%";
    //
    //    try (Connection conn = KoneksiDB.getConnection();
    //         PreparedStatement ps = conn.prepareStatement(sql)) {
    //
    //        ps.setString(1, filter);
    //        ps.setString(2, filter);
    //        ps.setString(3, pola);
    //        ps.setString(4, pola);
    //        ps.setString(5, pola);
    //
    //        try (ResultSet rs = ps.executeQuery()) {
    //
    //            while (rs.next()) {
    //                list.add(new Mahasiswa(
    //                    rs.getString("nim"),
    //                    rs.getString("nama"),
    //                    rs.getString("kode_prodi"),
    //                    rs.getString("nama_prodi"),
    //                    rs.getInt("angkatan")
    //                ));
    //            }
    //        }
    //    }
    //
    //    return list;
    //}

    
    
    public void insert(Mahasiswa m) throws SQLException {
        String sql = "INSERT INTO tb_mahasiswa (nim, nama, kode_prodi, angkatan) VALUES (?, ?, ?, ?)";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getNim());
            ps.setString(2, m.getNama());
            ps.setString(3, m.getKodeProdi());
            ps.setInt(4, m.getAngkatan());
            ps.executeUpdate();
        }
    }
    public void update(Mahasiswa m) throws SQLException {
        String sql = "UPDATE tb_mahasiswa SET nama = ?, kode_prodi = ?, angkatan = ? WHERE nim = ?";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getNama());
            ps.setString(2, m.getKodeProdi());
            ps.setInt(3, m.getAngkatan());
            ps.setString(4, m.getNim());
            ps.executeUpdate();
        }
    }

    public void delete(String nim) throws SQLException {
        String sql = "DELETE FROM tb_mahasiswa WHERE nim = ?";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nim);
            ps.executeUpdate();
        }
    }
    
    public List<Mahasiswa> searchJoin(String keyword, String filterProdi)
            throws SQLException {

        List<Mahasiswa> list = new ArrayList<>();

        String sql = "SELECT m.nim, m.nama, m.kode_prodi, p.nama_prodi, m.angkatan "
                   + "FROM tb_mahasiswa m "
                   + "INNER JOIN tb_prodi p ON m.kode_prodi = p.kode_prodi "
                   + "WHERE (? = '' OR p.nama_prodi = ?) "
                   + "AND (m.nim LIKE ? OR m.nama LIKE ? OR p.nama_prodi LIKE ?) "
                   + "ORDER BY m.nim ASC";

        String pola = "%" + keyword.trim() + "%";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, filterProdi);
            ps.setString(2, filterProdi);
            ps.setString(3, pola);
            ps.setString(4, pola);
            ps.setString(5, pola);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Mahasiswa(
                        rs.getString("nim"),
                        rs.getString("nama"),
                        rs.getString("kode_prodi"),
                        rs.getString("nama_prodi"),
                        rs.getInt("angkatan")
                    ));
                }
            }
        }

        return list;
    }
}
