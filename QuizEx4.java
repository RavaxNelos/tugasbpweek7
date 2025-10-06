import java.util.Scanner;

public class QuizEx4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Variabel untuk menyimpan total harga dan jumlah pesanan
        double totalHarga = 0.0;
        int jumlahPesanan = 0;
        
        // Daftar menu minuman es (minimal 5 varian)
        // Harga: Es Teh Rp 5.000, Es Jeruk Rp 7.000, Es Sirup Rp 6.000, Es Campur Rp 8.000, Es Kelapa Rp 9.000
        
        System.out.println("=== SELAMAT DATANG DI KANTIN NKRI ===");
        System.out.println("Menu Minuman Es Tersedia:");
        System.out.println("1. Es Teh - Rp 5.000");
        System.out.println("2. Es Jeruk - Rp 7.000");
        System.out.println("3. Es Sirup - Rp 6.000");
        System.out.println("4. Es Campur - Rp 8.000");
        System.out.println("5. Es Kelapa - Rp 9.000");
        System.out.println("0. Selesai Pemesanan");
        System.out.println("=====================================");
        
        // Do-while loop untuk pemesanan berulang
        boolean lanjutPesan = true;
        do {
            System.out.print("Pilih menu (0-5): ");
            int pilihan = scanner.nextInt();
            
            // Switch case di dalam do-while untuk percabangan pilihan menu
            switch (pilihan) {
                case 1:
                    totalHarga += 5000;
                    jumlahPesanan++;
                    System.out.println("Anda memesan Es Teh. Harga: Rp 5.000");
                    break;
                case 2:
                    totalHarga += 7000;
                    jumlahPesanan++;
                    System.out.println("Anda memesan Es Jeruk. Harga: Rp 7.000");
                    break;
                case 3:
                    totalHarga += 6000;
                    jumlahPesanan++;
                    System.out.println("Anda memesan Es Sirup. Harga: Rp 6.000");
                    break;
                case 4:
                    totalHarga += 8000;
                    jumlahPesanan++;
                    System.out.println("Anda memesan Es Campur. Harga: Rp 8.000");
                    break;
                case 5:
                    totalHarga += 9000;
                    jumlahPesanan++;
                    System.out.println("Anda memesan Es Kelapa. Harga: Rp 9.000");
                    break;
                case 0:
                    System.out.println("Pemesanan selesai.");
                    lanjutPesan = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan pilih 0-5.");
                    break;
            }
            
            // Jika bukan 0, tanya lanjut (tapi loop dikontrol oleh lanjutPesan)
            if (pilihan != 0 && pilihan >= 1 && pilihan <= 5) {
                System.out.print("Ingin memesan lagi? (y/t): ");
                String lanjut = scanner.next();
                if (lanjut.equalsIgnoreCase("t")) {
                    lanjutPesan = false;
                }
            }
            
        } while (lanjutPesan);
        
        // Perhitungan diskon (10% jika total > Rp 20.000)
        double diskon = 0.0;
        if (totalHarga > 20000) {
            diskon = totalHarga * 0.10;
            System.out.println("Selamat! Anda mendapatkan diskon 10% karena total > Rp 20.000");
        }
        
        // Total bayar setelah diskon
        double totalBayar = totalHarga - diskon;
        
        // Tampilkan struk
        System.out.println("\n=== STRUK PEMBAYARAN ===");
        System.out.println("Jumlah item: " + jumlahPesanan);
        System.out.println("Total harga sebelum diskon: Rp " + String.format("%.0f", totalHarga));
        System.out.println("Diskon: Rp " + String.format("%.0f", diskon));
        System.out.println("Total yang harus dibayar: Rp " + String.format("%.0f", totalBayar));
        System.out.println("=========================");
        
        // Pilihan menu bayar (switch case sederhana untuk metode bayar)
        System.out.println("Pilih metode pembayaran:");
        System.out.println("1. Tunai");
        System.out.println("2. Transfer");
        System.out.print("Pilih (1/2): ");
        int metodeBayar = scanner.nextInt();
        
        switch (metodeBayar) {
            case 1:
                System.out.print("Masukkan jumlah uang tunai: Rp ");
                double uangTunai = scanner.nextDouble();
                if (uangTunai >= totalBayar) {
                    double kembalian = uangTunai - totalBayar;
                    System.out.println("Pembayaran tunai diterima.");
                    System.out.println("Kembalian: Rp " + String.format("%.0f", kembalian));
                } else {
                    System.out.println("Uang tunai tidak mencukupi. Pembayaran gagal.");
                }
                break;
            case 2:
                System.out.print("Masukkan nomor rekening tujuan (contoh): ");
                scanner.nextLine(); // Clear buffer
                String norek = scanner.nextLine();
                System.out.println("Pembayaran via transfer ke rekening: " + norek);
                System.out.println("Total transfer: Rp " + String.format("%.0f", totalBayar));
                System.out.println("Terima kasih! Pembayaran diterima.");
                break;
            default:
                System.out.println("Metode pembayaran tidak valid.");
                break;
        }
        
        System.out.println("\nTerima kasih telah berbelanja di Kantin NKRI!");
        scanner.close();
    }
}
