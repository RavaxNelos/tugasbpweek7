import java.util.Scanner; // Mengimpor kelas Scanner untuk menerima input dari pengguna

/**
 *
 * @author Ravanelo
 */
public class QuizEx1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in); // Membaca input dari pengguna

        // Variabel untuk menyimpan jumlah kehadiran tiap prodi 
        int kehadiranSI = 0; // Sistem informasi
        int kehadiranIF = 0; // Informatika
        int kehadiranSD = 0; // Sains Data

        String ulang; // Variabel untuk menampung pilihan pengguna apakah ingin mengulang input atau tidak

        do { // Awal perulangan do-while (dijalankan minimal sekali)
            System.out.println("\n=== APLIKASI KEHADIRAN MAHASISWA FASILKOM ===");
            System.out.println("Pilihan Prodi:"); // Menampilkan daftar pilihan prodi   
            System.out.println("1. Sistem Informasi");
            System.out.println("2. Informatika");
            System.out.println("3. Sains Data");

            System.out.print("Masukkan pilihan prodi (1-3): ");  // Meminta user memasukkan nomor prodi
            int pilihan = input.nextInt(); // Menyimpan input pilihan ke variabel 'pilihan'

            System.out.print("Masukkan jumlah mahasiswa yang hadir: "); // Meminta input jumlah mahasiswa
            int jumlah = input.nextInt(); // Menyimpan input jumlah ke variabel 'jumlah'

            // Percabangan untuk menentukan prodi
            if (pilihan == 1) {
                // Perulangan for di dalam if
                for (int i = 1; i <= jumlah; i++) { // Perulangan untuk menampilkan mahasiswa hadir sebanyak 'jumlah' kali
                    System.out.println("Mahasiswa ke-" + i + " dari Sistem Informasi hadir.");  // Menampilkan urutan mahasiswa hadir
                }
                kehadiranSI += jumlah;  // Menambahkan jumlah mahasiswa yang hadir ke total Sistem Informasi

            } else if (pilihan == 2) {
                // Perulangan for di dalam else if
                for (int i = 1; i <= jumlah; i++) {
                    System.out.println("Mahasiswa ke-" + i + " dari Informatika hadir.");
                }
                kehadiranIF += jumlah;

            } else if (pilihan == 3) { // Menentukan prodi berdasarkan pilihan pengguna
                for (int i = 1; i <= jumlah; i++) {
                    System.out.println("Mahasiswa ke-" + i + " dari Sains Data hadir.");
                }
                kehadiranSD += jumlah;

            } else { // Jika input tidak sesuai (bukan 1, 2, atau 3)
                System.out.println("Pilihan prodi tidak valid!"); // Menampilkan pesan kesalahan
            }

             // 🟢 Rekap langsung setelah perulangan selesai
            System.out.println("\n=== REKAP SEMENTARA KEHADIRAN MAHASISWA FASILKOM ===");
            System.out.println("Total hadir Sistem Informasi: " + kehadiranSI + " mahasiswa");
            System.out.println("Total hadir Informatika     : " + kehadiranIF + " mahasiswa");
            System.out.println("Total hadir Sains Data      : " + kehadiranSD + " mahasiswa");
            
            System.out.print("\nApakah ingin menambah data lagi? (y/t): "); // Menanyakan apakah user ingin input lagi
            ulang = input.next(); // Menyimpan jawaban user ke variabel 'ulang'

        } while (ulang.equalsIgnoreCase("y")); // Jika user mengetik 'y' atau 'Y', perulangan akan diulang

        // Menampilkan total akhir
        System.out.println("\n=== REKAP KEHADIRAN MAHASISWA FASILKOM ===");
        System.out.println("Total hadir Sistem Informasi: " + kehadiranSI + " mahasiswa");
        System.out.println("Total hadir Informatika     : " + kehadiranIF + " mahasiswa");
        System.out.println("Total hadir Sains Data      : " + kehadiranSD + " mahasiswa");

        System.out.println("\nTerima kasih! Data kehadiran berhasil direkap.");
        input.close();
    }

}
