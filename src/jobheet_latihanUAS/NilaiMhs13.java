package jobheet_latihanUAS;
import java.util.Scanner;
public class NilaiMhs13 {
    public static void main(String[] args) {
        Scanner wika = new Scanner(System.in);
        Scanner input = new Scanner(System.in);
        double kuis, uts, uas;
        double tugas[]= new double[5];
        double totalTugas=0, rataTugas, na;
        int jumlahMahasiswa=1, jumlahLulus=0, jumlahTidakLulus=0;
        char tambah;
        String nama, status;

        do {
            totalTugas=0;
            System.out.println("==============DAFTAR NILAI MAHASISWA==============");
            System.out.print("Masukan nama anda : ");
            nama = input.nextLine();

            do {
                System.out.print("Masukan nilai kuis : ");
                kuis = wika.nextDouble();
    
                if (kuis <0 || kuis >100) {
                System.out.println("Nilai tidak valid");
            } 
            } while (kuis <0 || kuis >100);
    
            do {
                System.out.print("Masukan nilai uts : ");
                uts = wika.nextDouble();
    
                if (uts <0 || uts >100) {
                System.out.println("Nilai tidak valid");
            } 
            } while (uts <0 || uts >100);
    
            do {
                System.out.print("Masukan nilai uas : ");
                uas = wika.nextDouble();
    
                if (uas <0 || uas >100) {
                System.out.println("Nilai tidak valid");
            } 
            } while (uas <0 || uas >100);
    
            for (int i = 0; i < tugas.length; i++) {
                do {
                    System.out.print("Masukan nilai tugas ke-" + (i+1) + " : ");
                    tugas[i]=wika.nextDouble();
    
                    if (tugas[i] <0 || tugas[i] >100) {
                        System.out.println("Nilai tidak valid");
                    }
                } while (tugas[i] <0 || tugas[i] >100);
    
                totalTugas+=tugas[i];
                
    
            }
    
            rataTugas= totalTugas/tugas.length;
            System.out.println("Rata-rata Tugas : " + rataTugas);
    
            na=hitungNA(kuis, uas, uts, rataTugas);
    
            System.out.println("Nilai akhir : " + na);
            status=cariStatus(na);

            if (status=="lulus") {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }
            System.out.println("Status kelulusan : " + status); 
            System.out.println("=====================================");

            System.out.print("ingin tambah ? ");
            tambah = wika.next().charAt(0);

            if (tambah == 'y' || tambah == 'Y') {
                jumlahMahasiswa++;
            }
           
        } while (tambah == 'y' || tambah == 'Y');

        System.out.println("Jumlah mahasiswa : " + jumlahMahasiswa);
        System.out.println("Jumlah mahasiswa yang lulus : " + jumlahLulus);
        System.out.println("Jumlah mahasiswa yang tidak lulus : " + jumlahTidakLulus);

        wika.close();
        input.close();
        
    }

    static double hitungNA(double kuis, double uas, double uts, double rataTugas){
        double na;

        na = (0.35*kuis)+ (0.15*uts)+(0.30 * uas) + (0.20 * rataTugas);

        return na;
    }

    static String cariStatus (double na){
        String status = "";
        if (na>50) {
            status = "lulus";
        } else {
            status = "tidak lulus";
        }

        return status;
    }


    
    
}
