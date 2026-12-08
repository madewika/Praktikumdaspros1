package jobsheet11_pertemuan14;
import java.util.Scanner;
public class HitungBalok13 {
    public static void main(String[] args) {
        Scanner wika = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.print("Masukan panjang : ");
        p = wika.nextInt();
        System.out.print("Masukan lebar : ");
        l = wika.nextInt();
        System.out.print("Masukan tinggi : ");
        t = wika.nextInt();

        L = hitungLuas(p, l);
        vol = hitungVolume(t, p, l);

        System.out.println("Luas persegi panjang adalah " + L);

        System.out.println("Volume balok adalah " + vol);
    }

    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }
}
