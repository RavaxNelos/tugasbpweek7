import java.util.Random;
import java.util.Scanner;

public class QuizEx3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        // Generate angka acak antara 1-10
        int secretNumber = random.nextInt(10) + 1;
        int attempts = 0; // Counter untuk kesempatan
        boolean menang = false; // Flag untuk menang/kalah
        
        System.out.println("Selamat datang di permainan Tebak Angka!");
        System.out.println("Saya telah memilih angka acak antara 1-10.");
        System.out.println("Anda memiliki 3 kesempatan untuk menebaknya.");
        
        // Do-while loop untuk 3 kesempatan
        do {
            attempts++; // Increment counter kesempatan
            
            System.out.print("Kesempatan ke-" + attempts + ": Masukkan tebakan Anda (1-10): ");
            int guess = scanner.nextInt();
            
            // Percabangan utama: if, else if, else di dalam perulangan
            if (guess == secretNumber) {
                // Nested if untuk konfirmasi menang
                if (attempts == 1) {
                    System.out.println("Selamat! Anda menebak dengan benar pada kesempatan pertama!");
                } else {
                    System.out.println("Selamat! Anda menebak dengan benar pada kesempatan ke-" + attempts + "!");
                }
                menang = true;
                break; // Keluar dari loop jika menang
            } else if (guess < secretNumber) {
                // Nested if untuk petunjuk terlalu kecil
                if (attempts < 3) {
                    System.out.println("Tebakan Anda terlalu kecil. Coba lagi!");
                } else {
                    System.out.println("Tebakan Anda terlalu kecil. Sayang sekali, kesempatan habis!");
                }
            } else {
                // Nested if untuk petunjuk terlalu besar
                if (attempts < 3) {
                    System.out.println("Tebakan Anda terlalu besar. Coba lagi!");
                } else {
                    System.out.println("Tebakan Anda terlalu besar. Sayang sekali, kesempatan habis!");
                }
            }
            
        } while (attempts < 3 && !menang); // Kondisi: kurang dari 3 kesempatan dan belum menang
        
        // Setelah loop selesai, cek hasil akhir
        if (!menang) {
            System.out.println("Maaf, Anda gagal menebak angka yang benar.");
            System.out.println("Angka yang saya pilih adalah: " + secretNumber);
        }
        
        scanner.close();
    }
}
