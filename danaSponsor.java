import java.util.Scanner;

public class danaSponsor {
    public static void main(String[] args) {
        double publikasi = 300000;
        double dekorasi = 500000;
        double komsumsiPanitia = 500000;
        double hadiah = 4000000;
        double operasional = 500000;
        double konsumsiPerserta = 75000;
        double honor = 75000;
        double pendaftaran = 50000;
        double danaPOLINEMA = 0.6;
         
        Scanner sc = new Scanner(System.in);

        //input jumlah tim
        System.out.println("masukkan jumlah tim: ");
        int tim= sc.nextInt();

        double totalBiaya = publikasi+dekorasi+komsumsiPanitia+hadiah+operasional+(honor*tim)+(konsumsiPerserta*tim);
        double totalDana = (totalBiaya*danaPOLINEMA) ;
        int danaSponsor = (int) (totalBiaya - totalDana - (pendaftaran*tim));

        System.out.println("Dana yang dibutuhkan dari sponsor adalah: Rp " + danaSponsor);
        System.out.println(totalBiaya);
    }
}
