import java.util.Scanner;

public class QuizEx5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Harga tiket normal (x rupiah) - diasumsikan Rp 50.000 untuk contoh
        double hargaNormal = 50000.0;
        double diskonPersen = 50.0; // Diskon 50% untuk mahasiswa UPN usia 21 tahun (dapat disesuaikan)
        
        System.out.println("=== DISKON KHUSUS ULANG TAHUN UPN VETERAN JATIM KE-66 & PT KERETA API KE-21 ===");
        System.out.println("Diskon khusus 50% untuk mahasiswa UPN berusia 21 tahun.");
        System.out.println("=================================================================================");
        
        // Do-while loop untuk memproses multiple penumpang
        boolean lanjutInput = true;
        do {
            // Input data penumpang
            System.out.print("Masukkan nama penumpang: ");
            String nama = scanner.nextLine();
            
            System.out.print("Masukkan kota keberangkatan: ");
            String kotaAsal = scanner.nextLine();
            
            System.out.print("Masukkan kota tujuan: ");
            String kotaTujuan = scanner.nextLine();
            
            System.out.print("Masukkan tahun lahir: ");
            int tahunLahir = scanner.nextInt();
            scanner.nextLine(); // Clear buffer
            
            System.out.print("Masukkan tahun keberangkatan: ");
            int tahunKeberangkatan = scanner.nextInt();
            scanner.nextLine(); // Clear buffer
            
            System.out.print("Apakah penumpang mahasiswa UPN? (ya/tidak): ");
            String statusMahasiswa = scanner.nextLine();
            
            // Hitung usia
            int usia = tahunKeberangkatan - tahunLahir;
            
            // Percabangan if di dalam do-while untuk menentukan diskon
            double hargaBayar = hargaNormal; // Default harga normal
            boolean dapatDiskon = false;
            
            if (statusMahasiswa.equalsIgnoreCase("ya") && usia == 21) {
                // Nested if untuk konfirmasi kondisi diskon
                if (usia == 21) {
                    double diskon = hargaNormal * (diskonPersen / 100.0);
                    hargaBayar = hargaNormal - diskon;
                    dapatDiskon = true;
                    System.out.println("Selamat! " + nama + " mendapatkan diskon 50% karena mahasiswa UPN berusia 21 tahun.");
                } else {
                    System.out.println("Usia tidak memenuhi syarat diskon (harus 21 tahun).");
                }
            } else if (statusMahasiswa.equalsIgnoreCase("ya")) {
                System.out.println("Mahasiswa UPN, tapi usia bukan 21 tahun. Tidak dapat diskon khusus.");
            } else {
                System.out.println("Bukan mahasiswa UPN. Harga normal diterapkan.");
            }
            
            // Tampilkan detail tiket
            System.out.println("\n=== DETAIL TIKET ===");
            System.out.println("Nama Penumpang: " + nama);
            System.out.println("Kota Keberangkatan: " + kotaAsal);
            System.out.println("Kota Tujuan: " + kotaTujuan);
            System.out.println("Usia: " + usia + " tahun");
            System.out.println("Status: " + (statusMahasiswa.equalsIgnoreCase("ya") ? "Mahasiswa UPN" : "Umum"));
            System.out.println("Harga Normal: Rp " + String.format("%.0f", hargaNormal));
            if (dapatDiskon) {
                System.out.println("Diskon: Rp " + String.format("%.0f", hargaNormal * (diskonPersen / 100.0)));
            }
            System.out.println("Harga yang Harus Dibayar: Rp " + String.format("%.0f", hargaBayar));
            System.out.println("======================\n");
            
            // Tanya lanjut input penumpang lain
            System.out.print("Ingin input penumpang lain? (ya/tidak): ");
            String lanjut = scanner.nextLine();
            if (lanjut.equalsIgnoreCase("tidak")) {
                lanjutInput = false;
            }
            
        } while (lanjutInput);
        
        System.out.println("Terima kasih telah menggunakan layanan PT Kereta Api!");
        scanner.close();
    }
}
