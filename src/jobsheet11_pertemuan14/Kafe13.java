package jobsheet11_pertemuan14;

public class Kafe13 {
    public static void main(String[] args) {
        Menu();
        
        int totalVarian = jumlahMenu();
        System.out.println("===========================");
        System.out.println("Jumlah menu yang tersedia di toko : " + totalVarian);
        
    }

    public static void Menu() {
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
