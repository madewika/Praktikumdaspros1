package jobsheet11_pertemuan14;
import java.util.Scanner;
public class HitungBalok13 {
    public static void main(String[] args) {
        Scanner wika = new Scanner(System.in);
        int p, l, t, L, vol, lp;

        for (int i = 1; i <=3; i++) {
            System.out.println("=== Balok ke-" + i + " ===");
            System.out.print("Masukkan panjang : ");
            p = wika.nextInt();
            System.out.print("Masukkan lebar   : ");
            l = wika.nextInt();
            System.out.print("Masukkan tinggi  : ");
            t = wika.nextInt();

            vol = hitungVolume(t, p, l);
            lp = hitungLuasPermukaanBalok(p, l, t);

            System.out.println("Volume Balok ke-" + i + "         : " + vol);
            System.out.println("Luas Permukaan Balok ke-" + i + " : " + lp);
            System.out.println();
        }

    }

    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        int luasPermukaan = 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
        return luasPermukaan;
    }
}

// package jobsheet11_pertemuan14;
// import java.util.Scanner;
// public class HitungBalokTanpaFungsi13 {
//     public static void main(String[] args) {
//         Scanner wika = new Scanner(System.in);

//         System.out.println("=== Balok ke-1 ===");
//         System.out.print("Masukkan panjang : ");
//         int p1 = wika.nextInt();
//         System.out.print("Masukkan lebar   : ");
//         int l1 = wika.nextInt();
//         System.out.print("Masukkan tinggi  : ");
//         int t1 = wika.nextInt();

//         int vol1 = p1 * l1 * t1;
//         int lp1 = 2 * ((p1 * l1) + (p1 * t1) + (l1 * t1));
//         System.out.println("Volume Balok ke-1         : " + vol1);
//         System.out.println("Luas Permukaan Balok ke-1 : " + lp1);
//         System.out.println();

//         // Balok ke-2
//         System.out.println("=== Balok ke-2 ===");
//         System.out.print("Masukkan panjang : ");
//         int p2 = wika.nextInt();
//         System.out.print("Masukkan lebar   : ");
//         int l2 = wika.nextInt();
//         System.out.print("Masukkan tinggi  : ");
//         int t2 = wika.nextInt();

//         int vol2 = p2 * l2 * t2;
//         int lp2 = 2 * ((p2 * l2) + (p2 * t2) + (l2 * t2));
//         System.out.println("Volume Balok ke-2         : " + vol2);
//         System.out.println("Luas Permukaan Balok ke-2 : " + lp2);
//         System.out.println();

//         // Balok ke-3
//         System.out.println("=== Balok ke-3 ===");
//         System.out.print("Masukkan panjang : ");
//         int p3 = wika.nextInt();
//         System.out.print("Masukkan lebar   : ");
//         int l3 = wika.nextInt();
//         System.out.print("Masukkan tinggi  : ");
//         int t3 = wika.nextInt();

//         int vol3 = p3 * l3 * t3;
//         int lp3 = 2 * ((p3 * l3) + (p3 * t3) + (l3 * t3));
//         System.out.println("Volume Balok ke-3         : " + vol3);
//         System.out.println("Luas Permukaan Balok ke-3 : " + lp3);

//     }
// }
