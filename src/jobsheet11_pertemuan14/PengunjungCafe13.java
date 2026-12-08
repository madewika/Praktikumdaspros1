package jobsheet11_pertemuan14;

public class PengunjungCafe13 {
    public static void main(String[] args) {
        daftarPengunjung(1, "Ali", "Budi", "Citra");
        daftarPengunjung(2, "Andi");
        daftarPengunjung(3, "Doni", "Eti", "Fahmi", "Galih");

        System.out.println("==============================================");

        int total1 = hitungTotalBelanja(15000);
        System.out.println("Total belanja (1 item): Rp" + total1);

        int total3 = hitungTotalBelanja(15000, 20000, 12000);
        System.out.println("Total belanja (3 item): Rp" + total3);

        int total5 = hitungTotalBelanja(15000, 20000, 22000, 12000, 10000);
        System.out.println("Total belanja (5 item): Rp" + total5);
    }

    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Nomor Meja : " + nomorMeja);
        System.out.println("Daftar Pengunjung : ");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    public static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }
}
