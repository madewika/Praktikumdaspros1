package jobsheet11_pertemuan14;

public class PengunjungCafe13 {
    public static void main(String[] args) {
      String[] tamu = {"Ali", "Budi", "Citra"};
      daftarPengunjung(tamu);
    }

    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Pengunjung : ");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }
}
