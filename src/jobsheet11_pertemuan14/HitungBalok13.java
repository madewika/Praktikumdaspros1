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

        L = p*l;
        System.out.println("Luas persegi panjang adalah " + L);

        vol=p*l*t;
        System.out.println("Volume balok adalah " + vol);
    }


       
}
