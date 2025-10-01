import java.util.Scanner;


public class biayaListrik {
    public static void main(String[] args) {
        double biayaTetap = 50000;
        double tarif = 1500;
        double PPN = 0.1;
        
        Scanner sc = new Scanner(System.in);

        //input kwh
        System.out.println("Masukkan KWH yang digunakan: ");
        double KWH = sc.nextDouble();

        //menghitung biaya tambahan
        double biayaTambahan = tarif*KWH;

        //menghitung biaya sebelum PPN
        double biayaNonPPN = biayaTetap + biayaTambahan;

        //menghitung ppn
        double jumlahPPN= biayaNonPPN*PPN;

        // menghitung biaya yang harus dibayar konsumen
        int totalBiaya = (int) (biayaNonPPN-jumlahPPN);

        System.out.println("Biaya yang harus anda bayar adalah: Rp "+totalBiaya);
    }
    
}
