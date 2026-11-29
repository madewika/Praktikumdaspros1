package jobsheet10_pertemuan13;
import java.util.Scanner;
public class SIAKAD13 {
    public static void main(String[] args) {
        Scanner wika = new Scanner(System.in);

        System.out.print("Masukan jumlah mahasiswa : ");
        int jmlhMahasiswa = wika.nextInt();

        System.out.print("Masukan jumlah matkul : ");
        int jmlhMatkul = wika.nextInt();
        
        int nilai[][] = new int [jmlhMahasiswa][jmlhMatkul];
        
        for (int i = 0; i < nilai.length; i++) { 
            System.out.println("Input nilai mahasiswa ke-" + (i + 1));
            double totalPerSiswa = 0;

            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print("Nilai mata kuliah " + (j + 1) + ": ");
                nilai[i][j] = wika.nextInt(); 
                totalPerSiswa += nilai[i][j];
            }

            System.out.println("Nilai rata-rata: " + ( (double) totalPerSiswa / nilai[i].length));
        }

        System.out.println("Rata-rata nilai setiap mata kuliah : ");

        for (int j = 0; j < nilai[0].length; j++) {
            double totalPerMatkul = 0;

            for (int i = 0; i < nilai.length; i++) {
                totalPerMatkul += nilai[i][j];
            }

            System.out.println("Mata kuliah " + (j + 1) + ": " + (totalPerMatkul / nilai.length));
        }

      
        
    }        

    
}
