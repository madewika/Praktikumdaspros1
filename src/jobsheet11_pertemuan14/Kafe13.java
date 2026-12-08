package jobsheet11_pertemuan14;
import java.util.Scanner;
public class Kafe13 {
    public static void main(String[] args) {
        Scanner wika = new Scanner(System.in);

        System.out.print("Masukan nama pelanggan : ");
        String nama = wika.nextLine();

        System.out.print("Masukan Status member (true/false) : ");
        boolean isMember = wika.nextBoolean();

        System.out.println();
        Menu (nama, isMember);
        
        int totalKeseluruhan=0;
        String lanjut;
        do {
            System.out.print("Pilih Menu : ");
            int pilihMenu = wika.nextInt();

            if (pilihMenu < 1 || pilihMenu > 6) {
                System.out.println("Menu tidak tersedia");
            } else {
                System.out.print("Banyaknya Menu : ");
                int banyakMenu = wika.nextInt();

                int subtotal = hitungTotalHarga13(pilihMenu, banyakMenu);
                totalKeseluruhan += subtotal;

            }
            System.out.print("Apakah ingin memesan menu lain (y/n)? ");
            lanjut = wika.next();
            
        } while (lanjut.equalsIgnoreCase("y"));
       

        System.out.println("=====================================");
        System.out.println("Total belanjaan mu adalah Rp." + totalKeseluruhan);
        
    }

    public static void Menu(String nama, boolean isMember) {
        System.out.println("Selamat datang, " + nama + "!");
        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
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

    public static int hitungTotalHarga13(int pilihanMenu, int banyakItem){
        int[] hargaitems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargatotal = hargaitems [pilihanMenu-1]*banyakItem;
        return hargatotal;

    }
    

       
    
    
}
