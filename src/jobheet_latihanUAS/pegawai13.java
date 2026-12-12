package jobheet_latihanUAS;
import java.util.Scanner;
public class pegawai13 {
    public static void main(String[] args) {
        Scanner wika = new Scanner(System.in);

        System.out.print("Masukan banyaknya pegawai : ");
        int jumlahPegawai = wika.nextInt();
        wika.nextLine();

        String[] namaPegawai = new String[jumlahPegawai];
        int[][] pegawai = new int[jumlahPegawai][5];

        for (int i = 0; i < pegawai.length; i++) {
            System.out.println("==========DATA PEGAWAI KE-" + (i + 1) + "==========");
            System.out.print("Masukan nama pegawai : ");
            namaPegawai[i] = wika.nextLine();

            int totalJam = 0;
            for (int j = 0; j < pegawai[i].length; j++) {
                do {
                    System.out.print("Masukan jam kerja hari ke-" + (j + 1) + " : ");
                    pegawai[i][j] = wika.nextInt();

                    if (pegawai[i][j] < 0 || pegawai[i][j] > 12) {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                } while (pegawai[i][j] < 0 || pegawai[i][j] > 12);

                totalJam += pegawai[i][j];
            }
            wika.nextLine();

            int terbanyak = cariJamTerbanyak(pegawai[i]);
            String statusLembur = tentukanStatusLembur(totalJam);

            System.out.println("===================================");
            System.out.println("Nama          : " + namaPegawai[i]);
            System.out.println("Jam terbanyak : " + terbanyak);
            System.out.println("Total jam     : " + totalJam);
            System.out.println("Status        : " + statusLembur);
        }

        int[] totalPerHari = new int[5];
        int hariTertinggiIdx = 0;

        System.out.println("\n==========REKAP PER HARI==========");
        for (int j = 0; j < 5; j++) {
            int sumHari = 0;
            for (int i = 0; i < pegawai.length; i++) {
                sumHari += pegawai[i][j];
            }
            totalPerHari[j] = sumHari;
            System.out.println("Total jam hari ke-" + (j + 1) + " : " + totalPerHari[j]);

            if (totalPerHari[j] > totalPerHari[hariTertinggiIdx]) {
                hariTertinggiIdx = j;
            }
        }

        System.out.println("Hari dengan total jam tertinggi : Hari ke-" + (hariTertinggiIdx + 1)
                + " (" + totalPerHari[hariTertinggiIdx] + " jam)");
    }

    static int cariJamTerbanyak(int[] jamSatuPegawai) {
        int terbanyak = jamSatuPegawai[0];
        for (int i = 1; i < jamSatuPegawai.length; i++) {
            if (jamSatuPegawai[i] > terbanyak) {
                terbanyak = jamSatuPegawai[i];
            }
        }
        return terbanyak;
    }

    static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }
}