package jobsheet11_pertemuan14;
import java.util.Scanner;
public class TabungKerucut13 {

    public static double luasLingkaran(double r) {
        return Math.PI * r * r;
    }

    public static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t;
    }

    public static double luasPermukaanTabung(double r, double t) {
        double luasAlasDanTutup = 2 * luasLingkaran(r);
        double luasSelimut = 2 * Math.PI * r * t;
        return luasAlasDanTutup + luasSelimut;
    }

    public static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3.0;
    }

    public static void main(String[] args) {
        Scanner wika = new Scanner(System.in);
        int pilihan;
        double r, t;

        do {
            System.out.println();
            System.out.println("=== MENU PERHITUNGAN TABUNG & KERUCUT ===");
            System.out.println("1. Hitung Luas Lingkaran");
            System.out.println("2. Hitung Volume Tabung");
            System.out.println("3. Hitung Luas Permukaan Tabung");
            System.out.println("4. Hitung Volume Kerucut");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu (0-4): ");
            pilihan = wika.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan jari-jari (r): ");
                    r = wika.nextDouble();
                    System.out.println("Luas Lingkaran = " + luasLingkaran(r));
                    break;
                case 2:
                    System.out.print("Masukkan jari-jari (r): ");
                    r = wika.nextDouble();
                    System.out.print("Masukkan tinggi (t)   : ");
                    t = wika.nextDouble();
                    System.out.println("Volume Tabung = " + volumeTabung(r, t));
                    break;
                case 3:
                    System.out.print("Masukkan jari-jari (r): ");
                    r = wika.nextDouble();
                    System.out.print("Masukkan tinggi (t)   : ");
                    t = wika.nextDouble();
                    System.out.println("Luas Permukaan Tabung = " + luasPermukaanTabung(r, t));
                    break;
                case 4:
                    System.out.print("Masukkan jari-jari (r): ");
                    r = wika.nextDouble();
                    System.out.print("Masukkan tinggi (t)   : ");
                    t = wika.nextDouble();
                    System.out.println("Volume Kerucut = " + volumeKerucut(r, t));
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