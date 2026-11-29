package jobsheet10_pertemuan13;
import java.util.Scanner;
public class BioskopWithScanner13 {
    public static void main(String[] args) {
        Scanner wika = new Scanner(System.in);

        int baris, kolom, menu;
        String nama, pilihan;
        String [][] penonton = new String [4][2];

        while (true) {
            System.out.println("==========BIOSKOP==========");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu (1-3) : ");
            menu = wika.nextInt();
            wika.nextLine();

            if (menu==1) {
                while (true) {
                    System.out.print("Masukan nama : ");
                    nama = wika.nextLine();

                    while (true) {
                        System.out.print("Masukkan baris (1-" + penonton.length + "): ");
                        baris = wika.nextInt();
                        System.out.print("Masukkan kolom (1-" + penonton[0].length + "): ");
                        kolom = wika.nextInt();
                        wika.nextLine();

                        if (baris < 1 || baris > penonton.length || kolom < 1 || kolom > penonton[0].length) {
                            System.out.println("Peringatan: Nomor baris atau kolom tidak tersedia! Silakan masukkan kembali.");
                        } else if (penonton[baris - 1][kolom - 1] != null) {
                            System.out.println("Peringatan: Kursi pada baris " + baris + " kolom " + kolom + " sudah terisi oleh " + penonton[baris - 1][kolom - 1] + " Silakan pilih kursi lain.");
                        } else {
                            penonton[baris - 1][kolom - 1] = nama;
                            break;
                        } 

                    }

                    System.out.print("Input penonton lainnya? (y/n): ");
                    pilihan = wika.nextLine();
                    if (pilihan.equalsIgnoreCase("n")) {
                        break;
                    }
                }
            } else if (menu==2) {
                System.out.println("==================DAFTAR PENONTON==================");
                for (int i = 0; i < penonton.length; i++) {
                    for (int j = 0; j < penonton[i].length; j++) {
                        String isiKursi = (penonton[i][j] == null) ? "***" : penonton[i][j];
                        System.out.printf("%-12s", isiKursi);
                    }

                    System.out.println();
                }
            } else if (menu==3) {
                System.out.println("Program selesai. Terima kasih!");
                break;
            } else {
                System.out.println("Pilihan menu tidak valid. Silakan pilih 1, 2, atau 3.");
                
            } 
           
        }

        
    }
}
