package jobsheet11_pertemuan14;

public class PengunjungCafe13 {
    public static void main(String[] args) {
        daftarPengunjung(1, "Ali", "Budi", "Citra");
        daftarPengunjung(2, "Andi");
        daftarPengunjung(3, "Doni", "Eti", "Fahmi", "Galih");
    }

    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Nomor Meja : " + nomorMeja);
        System.out.println("Daftar Pengunjung : ");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }
}
