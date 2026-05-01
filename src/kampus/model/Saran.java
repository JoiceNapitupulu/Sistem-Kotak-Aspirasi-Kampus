package kampus.model;

import kampus.driver.DatabaseConfig;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Saran {
    private int id;
    private String kategori;
    private String isiSaran;
    private String nimPengirim;

    public Saran(String kategori, String isiSaran, String nimPengirim) {
        this.kategori = kategori;
        this.isiSaran = isiSaran;
        this.nimPengirim = nimPengirim;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public String getIsiSaran() {
        return isiSaran;
    }

    public void setIsiSaran(String isiSaran) {
        this.isiSaran = isiSaran;
    }

    public String getNimPengirim() {
        return nimPengirim;
    }

    public void setNimPengirim(String nimPengirim) {
        this.nimPengirim = nimPengirim;
    }

    // Active Record Method: Menyimpan data ke database
    public void save() {
        String sql = "INSERT INTO saran (kategori, isi_saran, nim_pengirim) VALUES (?, ?, ?)";
        // Menggunakan try-with-resources untuk otomatis menutup Connection dan PreparedStatement
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, this.kategori);
            pstmt.setString(2, this.isiSaran);
            
            // Menangani jika NIM dikosongkan (anonim)
            if (this.nimPengirim == null || this.nimPengirim.trim().isEmpty()) {
                pstmt.setNull(3, java.sql.Types.VARCHAR);
            } else {
                pstmt.setString(3, this.nimPengirim);
            }
            
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows > 0) {
                System.out.println("Saran berhasil disimpan!");
            }
        } catch (SQLException e) {
            System.err.println("Gagal menyimpan saran: " + e.getMessage());
        }
    }

    // Active Record Method: Mengambil semua data dari database
    public static void tampilkanSemuaSaran() {
        String sql = "SELECT * FROM saran ORDER BY id ASC";
        // Menggunakan try-with-resources untuk otomatis menutup Connection, Statement, dan ResultSet
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            System.out.println("\n=== Daftar Saran ===");
            boolean adaData = false;
            
            while (rs.next()) {
                adaData = true;
                int id = rs.getInt("id");
                String kategori = rs.getString("kategori");
                String isiSaran = rs.getString("isi_saran");
                String nimPengirim = rs.getString("nim_pengirim");
                
                if (nimPengirim == null || nimPengirim.trim().isEmpty()) {
                    nimPengirim = "Anonim";
                }
                
                System.out.println("ID       : " + id);
                System.out.println("Kategori : " + kategori);
                System.out.println("Isi Saran: " + isiSaran);
                System.out.println("Pengirim : " + nimPengirim);
                System.out.println("-------------------------");
            }
            
            if (!adaData) {
                System.out.println("Belum ada saran yang tersimpan.");
            }
        } catch (SQLException e) {
            System.err.println("Gagal menampilkan daftar saran: " + e.getMessage());
        }
    }
}
