package jobsheet11_pertemuan14;
import java.util.Scanner;
public class Kafe13 {
    public static void main(String[] args) {
        Scanner wika = new Scanner(System.in);

        System.out.print("Masukan nama pelanggan : ");
        String nama = wika.nextLine();

        System.out.print("Masukan Status member (true/false) : ");
        boolean isMember = wika.nextBoolean();

        System.out.print("Masukan jam kunjungan (0-23) : ");
        int jam = wika.nextInt();

        System.out.println();
        Menu (nama, isMember, jam);
        
        int totalVarian = jumlahMenu();
        System.out.println("===========================");
        System.out.println("Jumlah menu yang tersedia di toko : " + totalVarian);
        
    }

    public static void Menu(String nama, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + nama + "!");
        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        if (jamKunjung>=14 && jamKunjung<=16 ) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }

        System.out.println("=====MENU RESTAURANT=====");
        System.out.println("1. Kopi Hitam - Rp.15.000");
        System.out.println("2. Cappuccino - Rp.20.000");
        System.out.println("3. Latte - Rp.22.000");
        System.out.println("4. Teh Tarik - Rp.12.000");
        System.out.println("5. Roti Bakar- Rp.10.000");
        System.out.println("6. Mie Goreng - Rp.18.000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang anda inginkan");

    }
    public static int jumlahMenu() {
        return 6;
    }
    

       
    
    
}
