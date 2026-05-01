package kampus.driver;

import kampus.model.Saran;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n=== Sistem Kotak Aspirasi Kampus ===");
            System.out.println("1. Kirim Saran Baru");
            System.out.println("2. Lihat Daftar Saran");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            
            String pilihan = scanner.nextLine();
            
            if (pilihan.equals("1")) {
                System.out.println("Pilihan Kategori:");
                System.out.println("1. Akademik");
                System.out.println("2. Fasilitas");
                System.out.println("3. Pelayanan");
                System.out.println("4. Lainnya");
                System.out.print("Pilih nomor kategori: ");
                String pilKategori = scanner.nextLine();
                
                String kategori = "Lainnya"; // default
                if (pilKategori.equals("1")) {
                    kategori = "Akademik";
                } else if (pilKategori.equals("2")) {
                    kategori = "Fasilitas";
                } else if (pilKategori.equals("3")) {
                    kategori = "Pelayanan";
                }
                
                System.out.print("Masukkan Isi Saran: ");
                String isiSaran = scanner.nextLine();
                
                System.out.print("Masukkan NIM Pengirim (kosongkan jika anonim): ");
                String nimPengirim = scanner.nextLine();
                
                Saran saran = new Saran(kategori, isiSaran, nimPengirim);
                saran.save();
                
            } else if (pilihan.equals("2")) {
                Saran.tampilkanSemuaSaran();
                
            } else if (pilihan.equals("3")) {
                System.out.println("Terima kasih telah menggunakan Sistem Kotak Aspirasi Kampus.");
                break;
                
            } else {
                System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        }
        
        scanner.close();
    }
}
