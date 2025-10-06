import java.util.Scanner; // Mengimpor kelas Scanner untuk menerima input dari pengguna

/**
 *
 * @author Ravanelo
 */
public class QuizEx2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double saldo = 0;
        final double saldoMinimum = 5000;
        String ulang;

        System.out.println("=== BANK FASILKOM ===");
        System.out.print("Masukkan saldo awal Anda: Rp ");
        saldo = input.nextDouble();

        do {
            System.out.println("\n=== MENU TRANSAKSI ===");
            System.out.println("Kode Transaksi:");
            System.out.println("0 = Setor Uang");
            System.out.println("1 = Ambil Uang");

            System.out.print("Masukkan kode transaksi (O/1): ");
            String kode = input.next();

            if (kode.equalsIgnoreCase("0")) {
                System.out.print("Masukkan jumlah uang yang ingin disetor: Rp ");
                double setor = input.nextDouble();

                if (setor > 0) {
                    saldo += setor;
                    System.out.println("Setoran sebesar Rp " + setor + " berhasil.");
                } else {
                    System.out.println("Jumlah setoran tidak valid!");
                }

            } else if (kode.equalsIgnoreCase("1")) {
                System.out.print("Masukkan jumlah uang yang ingin diambil: Rp ");
                double ambil = input.nextDouble();

                if (ambil > saldo) {
                    System.out.println("Saldo tidak mencukupi untuk mengambil Rp " + ambil + "!");
                } else if ((saldo - ambil) < saldoMinimum) {
                    System.out.println("Transaksi gagal! Saldo minimal Rp 5.000 harus tersisa.");
                } else {
                    saldo -= ambil;
                    System.out.println("Penarikan sebesar Rp " + ambil + " berhasil.");
                }

            } else {
                System.out.println("Kode transaksi tidak dikenali!");
            }

            System.out.println("Saldo Anda sekarang: Rp " + saldo);

            if (saldo <= saldoMinimum) {
                System.out.println("Saldo Anda mencapai batas minimum. Transaksi tidak dapat dilanjutkan.");
                break;
            }

            System.out.print("\nApakah ingin melakukan transaksi lagi? (y/t): ");
            ulang = input.next();

        } while (ulang.equalsIgnoreCase("y"));

        System.out.println("\n=== TRANSAKSI SELESAI ===");
        System.out.println("Saldo akhir Anda: Rp " + saldo);
        System.out.println("Terima kasih telah menggunakan layanan Bank Fasilkom!");
        input.close();
    }
}