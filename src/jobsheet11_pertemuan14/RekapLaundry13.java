package jobsheet11_pertemuan14;
import java.util.Scanner;
public class RekapLaundry13 {

    public static void inputData(int[][] data, String[] layanan, String[] hari, Scanner wika) {
        System.out.println();
        System.out.println("=== INPUT DATA BERAT CUCIAN (KG) ===");
        for (int i = 0; i < layanan.length; i++) {
            for (int j = 0; j < hari.length; j++) {
                System.out.print("Berat " + layanan[i] + " pada " + hari[j] + " (kg): ");
                data[i][j] = wika.nextInt();
            }
        }
    }

    public static void tampilTabel(int[][] data, String[] layanan, int[] hargaPerKg, String[] hari) {
        System.out.println();
        System.out.println("=== REKAP BERAT CUCIAN (KG) ===");
        System.out.print("Layanan         | Harga/kg | ");
        for (int j = 0; j < hari.length; j++) {
            System.out.print(hari[j] + " | ");
        }
        System.out.println("Total (kg)");
        System.out.println("---------------------------------------------------------------------------------");

        for (int i = 0; i < layanan.length; i++) {
            System.out.print(layanan[i] + " | Rp" + hargaPerKg[i] + "   | ");
            for (int j = 0; j < hari.length; j++) {
                System.out.print(data[i][j] + "       | ");
            }
            System.out.println(totalPerLayanan(data, i));
        }
    }

    public static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    public static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxTerbesar = 0;
        int totalTerbesar = totalPerLayanan(data, 0);

        for (int i = 1; i < layanan.length; i++) {
            int totalSekarang = totalPerLayanan(data, i);
            if (totalSekarang > totalTerbesar) {
                totalTerbesar = totalSekarang;
                idxTerbesar = i;
            }
        }

        System.out.println();
        System.out.println("Layanan dengan total berat tertinggi: " + layanan[idxTerbesar] + " (" + totalTerbesar + " kg)");
    }

    public static int hariTersibuk(int[][] data) {
        int jumlahHari = data[0].length;
        int idxHariTerbesar = 0;
        int totalHariTerbesar = 0;

        for (int i = 0; i < data.length; i++) {
            totalHariTerbesar += data[i][0];
        }

        for (int j = 1; j < jumlahHari; j++) {
            int totalHariIni = 0;
            for (int i = 0; i < data.length; i++) {
                totalHariIni += data[i][j];
            }
            if (totalHariIni > totalHariTerbesar) {
                totalHariTerbesar = totalHariIni;
                idxHariTerbesar = j;
            }
        }

        return idxHariTerbesar;
    }

    public static void hitungPendapatan(int[][] data, String[] layanan, int[] hargaPerKg, int jumlahHari) {
        System.out.println();
        System.out.println("=== PENDAPATAN PER LAYANAN DAN TOTAL ===");
        int totalPendapatan = 0;

        for (int i = 0; i < layanan.length; i++) {
            int totalKg = totalPerLayanan(data, i);
            int pendapatanLayanan = totalKg * hargaPerKg[i];
            totalPendapatan += pendapatanLayanan;
            System.out.println("Pendapatan " + layanan[i] + " (" + totalKg + " kg): Rp" + pendapatanLayanan);
        }

        System.out.println("Total pendapatan selama " + jumlahHari + " hari: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        Scanner wika = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = wika.nextInt();

        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = wika.nextInt();
        wika.nextLine();

        String[] layanan = new String[jumlahLayanan];
        int[] hargaPerKg = new int[jumlahLayanan];

        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.print("Masukkan nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = wika.nextLine();

            System.out.print("Masukkan harga per kg untuk " + layanan[i] + ": ");
            hargaPerKg[i] = wika.nextInt();
            wika.nextLine();
        }

        String[] hari = new String[jumlahHari];
        for (int j = 0; j < jumlahHari; j++) {
            hari[j] = "Hari ke-" + (j + 1);
        }

        int[][] dataBerat = new int[jumlahLayanan][jumlahHari];

        inputData(dataBerat, layanan, hari, wika);
        tampilTabel(dataBerat, layanan, hargaPerKg, hari);
        tampilLayananTertinggi(dataBerat, layanan);

        int idxSibuk = hariTersibuk(dataBerat);
        System.out.println("Hari tersibuk adalah: " + hari[idxSibuk] + " (indeks ke-" + idxSibuk + ")");

        hitungPendapatan(dataBerat, layanan, hargaPerKg, jumlahHari);

        wika.close();
    }
}

// package jobsheet11_pertemuan14;
// import java.util.Scanner;
// public class RekapLaundry13 {

//     public static void inputData(int[][] data, String[] layanan, String[] hari, Scanner wika) {
//         System.out.println("=== INPUT DATA BERAT CUCIAN (KG) ===");
//         for (int i = 0; i < layanan.length; i++) {
//             for (int j = 0; j < hari.length; j++) {
//                 System.out.print("Berat " + layanan[i] + " hari " + hari[j] + " (kg): ");
//                 data[i][j] = wika.nextInt();
//             }
//         }
//     }

//     public static void tampilTabel(int[][] data, String[] layanan, int[] hargaPerKg, String[] hari) {
//         System.out.println();
//         System.out.println("=== REKAP BERAT CUCIAN (KG) ===");
//         System.out.print("Layanan         | Harga/kg | ");
//         for (int j = 0; j < hari.length; j++) {
//             System.out.print(hari[j] + "   | ");
//         }
//         System.out.println("Total (kg)");
//         System.out.println("---------------------------------------------------------------------------------");

//         for (int i = 0; i < layanan.length; i++) {
//             System.out.print(layanan[i] + " | Rp" + hargaPerKg[i] + "   | ");
//             for (int j = 0; j < hari.length; j++) {
//                 System.out.print(data[i][j] + "      | ");
//             }
//             System.out.println(totalPerLayanan(data, i));
//         }
//     }

//     public static int totalPerLayanan(int[][] data, int idxLayanan) {
//         int total = 0;
//         for (int j = 0; j < data[idxLayanan].length; j++) {
//             total += data[idxLayanan][j];
//         }
//         return total;
//     }

//     public static void tampilLayananTertinggi(int[][] data, String[] layanan) {
//         int idxTerbesar = 0;
//         int totalTerbesar = totalPerLayanan(data, 0);

//         for (int i = 1; i < layanan.length; i++) {
//             int totalSekarang = totalPerLayanan(data, i);
//             if (totalSekarang > totalTerbesar) {
//                 totalTerbesar = totalSekarang;
//                 idxTerbesar = i;
//             }
//         }

//         System.out.println();
//         System.out.println("Layanan dengan total berat tertinggi: " + layanan[idxTerbesar] + " (" + totalTerbesar + " kg)");
//     }

//     public static int hariTersibuk(int[][] data) {
//         int jumlahHari = data[0].length;
//         int idxHariTerbesar = 0;
//         int totalHariTerbesar = 0;

//         for (int i = 0; i < data.length; i++) {
//             totalHariTerbesar += data[i][0];
//         }

//         for (int j = 1; j < jumlahHari; j++) {
//             int totalHariIni = 0;
//             for (int i = 0; i < data.length; i++) {
//                 totalHariIni += data[i][j];
//             }
//             if (totalHariIni > totalHariTerbesar) {
//                 totalHariTerbesar = totalHariIni;
//                 idxHariTerbesar = j;
//             }
//         }

//         return idxHariTerbesar;
//     }

//     public static void hitungPendapatan(int[][] data, String[] layanan, int[] hargaPerKg) {
//         System.out.println();
//         System.out.println("=== PENDAPATAN PER LAYANAN DAN TOTAL ===");
//         int totalPendapatan = 0;

//         for (int i = 0; i < layanan.length; i++) {
//             int totalKg = totalPerLayanan(data, i);
//             int pendapatanLayanan = totalKg * hargaPerKg[i];
//             totalPendapatan += pendapatanLayanan;
//             System.out.println("Pendapatan " + layanan[i] + " (" + totalKg + " kg): Rp" + pendapatanLayanan);
//         }

//         System.out.println("Total pendapatan selama 6 hari: Rp" + totalPendapatan);
//     }

//     public static void main(String[] args) {
//         Scanner wika = new Scanner(System.in);

//         String[] layanan = {"Cuci Kering  ", "Cuci Setrika ", "Setrika Saja ", "Express      "};
//         int[] hargaPerKg = {6000, 8000, 5000, 12000};
//         String[] hari = {"Senin ", "Selasa", "Rabu  ", "Kamis ", "Jumat ", "Sabtu "};
//         int[][] dataBerat = new int[layanan.length][hari.length];

//         inputData(dataBerat, layanan, hari, wika);
//         tampilTabel(dataBerat, layanan, hargaPerKg, hari);
//         tampilLayananTertinggi(dataBerat, layanan);

//         int idxSibuk = hariTersibuk(dataBerat);
//         System.out.println("Hari tersibuk adalah: " + hari[idxSibuk].trim() + " (indeks ke-" + idxSibuk + ")");

//         hitungPendapatan(dataBerat, layanan, hargaPerKg);

//         wika.close();
//     }
// }