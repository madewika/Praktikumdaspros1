package jobsheet11_pertemuan14;
import java.util.Scanner;
public class BankSampah13 {

    public static void tampilkanDaftarHarga() {
        System.out.println("=== DAFTAR HARGA SAMPAH PER KG ===");
        System.out.println("1. Plastik  : Rp 3.000 / kg");
        System.out.println("2. Kertas   : Rp 2.000 / kg");
        System.out.println("3. Logam    : Rp 10.000 / kg");
        System.out.println("4. Kaca     : Rp 1.500 / kg");
        System.out.println("=================================");
    }

    public static int hitungNilaiSampah(int jenis, double beratKg) {
        int[] hargaPerKg = {3000, 2000, 10000, 1500};
        return (int) (hargaPerKg[jenis - 1] * beratKg);
    }

    public static int hitungTotalSemua(int... nilaiSetoran) {
        int total = 0;
        for (int nilai : nilaiSetoran) {
            total += nilai;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner wika = new Scanner(System.in);
        int pilihan;
        int totalSaldo = 0;

        do {
            System.out.println();
            System.out.println("=== SISTEM BANK SAMPAH ===");
            System.out.println("1. Lihat Daftar Harga Sampah");
            System.out.println("2. Setor Sampah");
            System.out.println("3. Cek Total Saldo");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu (0-3): ");
            pilihan = wika.nextInt();

            switch (pilihan) {
                case 1:
                    tampilkanDaftarHarga();
                    break;
                case 2:
                    tampilkanDaftarHarga();
                    System.out.print("Pilih jenis sampah (1-4): ");
                    int jenis = wika.nextInt();
                    if (jenis < 1 || jenis > 4) {
                        System.out.println("Jenis sampah tidak valid!");
                    } else {
                        System.out.print("Masukkan berat sampah (kg): ");
                        double berat = wika.nextDouble();
                        int nilai = hitungNilaiSampah(jenis, berat);
                        totalSaldo = hitungTotalSemua(totalSaldo, nilai);
                        System.out.println("Nilai setoran: Rp " + nilai);
                    }
                    break;
                case 3:
                    System.out.println("Total saldo tabungan sampah: Rp " + totalSaldo);
                    break;
                case 0:
                    System.out.println("Program selesai. Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid, silakan coba lagi.");
                    break;
            }
        } while (pilihan != 0);

        wika.close();
    }
}