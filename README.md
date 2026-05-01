# Sistem Kotak Aspirasi Kampus

Aplikasi berbasis Console/CLI untuk menampung dan menampilkan aspirasi (saran) mahasiswa di lingkungan kampus. Aplikasi ini dibangun dengan mengimplementasikan prinsip **Object-Oriented Programming (OOP)** murni, menggunakan **JDBC murni** untuk koneksi database PostgreSQL, dan mengadopsi pola arsitektur **Active Record (ORM)**.

Proyek ini dibuat **tanpa** menggunakan *framework* eksternal (seperti Hibernate) dan **tanpa** fitur Lambda/Stream API.

---

## 🛠️ Persyaratan Sistem (Prerequisites)
1. **Java Development Kit (JDK):** Versi 8 atau lebih baru.
2. **Database:** PostgreSQL.
3. **JDBC Driver:** PostgreSQL JDBC Driver (misalnya `postgresql-42.x.x.jar`).

---

## 🗄️ Konfigurasi Database
Sebelum menjalankan aplikasi, Anda perlu menyiapkan database di PostgreSQL:

1. Buat database baru di PostgreSQL:
   ```sql
   CREATE DATABASE db_kampus;
   ```
2. Gunakan database `db_kampus` tersebut, lalu eksekusi query pembuatan tabel berikut:
   ```sql
   CREATE TABLE saran (
       id SERIAL PRIMARY KEY,
       kategori VARCHAR(50) NOT NULL,
       isi_saran TEXT NOT NULL,
       nim_pengirim VARCHAR(20)
   );
   ```
3. Sesuaikan *username* dan *password* database Anda pada class `src/kampus/driver/DatabaseConfig.java`:
   ```java
   private static final String USER = "postgres";
   private static final String PASSWORD = "password_anda_disini"; // contoh: "123456"
   ```

---

## 🚀 Cara Menjalankan Program

Jika menjalankan menggunakan Terminal/Command Prompt secara manual (pastikan file `.jar` PostgreSQL sudah diunduh):

1. **Kompilasi Kode:**
   ```bash
   javac -cp ".;path/to/postgresql-42.x.x.jar" src/kampus/driver/*.java src/kampus/model/*.java
   ```
2. **Jalankan Program:**
   ```bash
   java -cp ".;path/to/postgresql-42.x.x.jar;src" kampus.driver.Main
   ```
*(Catatan: Jika menggunakan IDE seperti IntelliJ IDEA, Eclipse, atau VS Code, cukup tambahkan file `postgresql.jar` ke dalam "Referenced Libraries" / "Build Path" project).*

---

## 💻 Contoh Penggunaan (Input & Output)

Berikut adalah simulasi alur eksekusi ketika aplikasi berjalan:

### 1. Skenario Kirim Saran (Beserta Identitas)
```text

=== Sistem Kotak Aspirasi Kampus ===
1. Kirim Saran Baru
2. Lihat Daftar Saran
3. Keluar
Pilih menu: 1
Pilihan Kategori:
1. Akademik
2. Fasilitas
3. Pelayanan
4. Lainnya
Pilih nomor kategori: 2
Masukkan Isi Saran: AC di Ruang Kelas 404 rusak dan sering bocor. Mohon segera diperbaiki.
Masukkan NIM Pengirim (kosongkan jika anonim): 12S24020
Saran berhasil disimpan!
```

### 2. Skenario Kirim Saran (Anonim)
```text

=== Sistem Kotak Aspirasi Kampus ===
1. Kirim Saran Baru
2. Lihat Daftar Saran
3. Keluar
Pilih menu: 1
Pilihan Kategori:
1. Akademik
2. Fasilitas
3. Pelayanan
4. Lainnya
Pilih nomor kategori: 3
Masukkan Isi Saran: Proses legalisir dokumen ijazah tolong lebih dipercepat dan dipermudah.
Masukkan NIM Pengirim (kosongkan jika anonim): 
Saran berhasil disimpan!
```

### 3. Skenario Melihat Daftar Saran
```text

=== Sistem Kotak Aspirasi Kampus ===
1. Kirim Saran Baru
2. Lihat Daftar Saran
3. Keluar
Pilih menu: 2

=== Daftar Saran ===
ID       : 1
Kategori : Fasilitas
Isi Saran: AC di Ruang Kelas 404 rusak dan sering bocor. Mohon segera diperbaiki.
Pengirim : 22010101
-------------------------
ID       : 2
Kategori : Pelayanan
Isi Saran: Proses legalisir dokumen ijazah tolong lebih dipercepat dan dipermudah.
Pengirim : Anonim
-------------------------
```

### 4. Skenario Keluar Aplikasi
```text

=== Sistem Kotak Aspirasi Kampus ===
1. Kirim Saran Baru
2. Lihat Daftar Saran
3. Keluar
Pilih menu: 3
Terima kasih telah menggunakan Sistem Kotak Aspirasi Kampus.
```
