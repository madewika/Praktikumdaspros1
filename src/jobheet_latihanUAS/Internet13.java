package jobheet_latihanUAS;
import java.util.Scanner;
public class Internet13 {
    public static void main(String[] args) {
        Scanner wika = new Scanner(System.in);

        double[] internet = new double[5];
        int jumlahGagal = 0;

        for (int i = 0; i < internet.length; i++) {
            System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
            internet[i] = wika.nextDouble();

            if (internet[i] == 0) {
                jumlahGagal++;
            }
        }

        double rata = hitungRataRata(internet, jumlahGagal);
        String status = tentukanStatus(rata);

        System.out.println("======================================");
        System.out.println("Jumlah gagal                 : " + jumlahGagal);
        System.out.println("Rata rata kecepatan internet : " + rata);
        System.out.println("Kelayakan                    : " + status);
    }

    static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        double total = 0;
        int jumlahBerhasil = hasilUji.length - jumlahGagal;

        if (jumlahBerhasil == 0) {
            return 0;
        }

        for (double nilai : hasilUji) {
            total += nilai;
        }

        return total / jumlahBerhasil;
    }

    static String tentukanStatus(double rata) {
        if (rata >= 20) {
            return "LAYAK";
        } else {
            return "TIDAK LAYAK";
        }
    }
}