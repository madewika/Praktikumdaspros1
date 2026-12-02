package jobsheet10_pertemuan13;
import java.util.Scanner;
public class Tugas1 {
    public static void main(String[] args) {
        Scanner wika = new Scanner (System.in);
        int jmlhResponden = 10;
        int jmlhPertanyaan = 6 ;

        int survei[][] = new int [jmlhResponden][jmlhPertanyaan];

        double totalKeseluruhan = 0;

        for (int i = 0; i < survei.length; i++) {
            System.out.println("Responden ke-" + (i+1));
            double totalPerResponden = 0;

            for (int j = 0; j < survei[i].length; j++) {
                int jawaban;
                do {
                    System.out.print("  Pertanyaan ke-" + (j + 1) + " (1-5): ");
                    jawaban = wika.nextInt();

                    if (jawaban < 1 || jawaban > 5) {
                        System.out.println("Jawaban harus berada di rentang 1 sampai 5.");
                        continue;
                    }
                } while (jawaban < 1 || jawaban > 5);

                survei[i][j] = jawaban;
                totalPerResponden += jawaban;
                totalKeseluruhan += jawaban;
            }

            double rataResponden = totalPerResponden / survei[i].length;
            System.out.println("Rata-rata Responden ke-" + (i + 1) + " adalah " + rataResponden);
        }

        System.out.println("=== RATA-RATA SETIAP PERTANYAAN ===");
        for (int j = 0; j < survei[0].length; j++) {
            double totalPerPertanyaan = 0;

            for (int i = 0; i < survei.length; i++) {
                totalPerPertanyaan += survei[i][j];
            }

            double rataPertanyaan = totalPerPertanyaan / survei.length;
            System.out.println("Pertanyaan ke- " + (j + 1) + " adalah " + rataPertanyaan);
        }

        int totalData = survei.length * survei[0].length;
        double rataKeseluruhan = totalKeseluruhan / totalData;

        System.out.println("Rata-rata keseluruhan survei : " + rataKeseluruhan);
    }
    
}
