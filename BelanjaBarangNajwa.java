import java.util.Scanner;

public class BelanjaBarangNajwa {
    public static void main(String[] args) {
         Scanner input = new Scanner (System.in);
         System.out.println("Masukkan Nama Barang:");
         String namaBarang1 = input.nextLine();
         System.out.println("Masukkan Harga Barang:");
         double hargaBarang1 = input.nextDouble();
         System.out.println("Masukkan Nama Barang:");
         String namaBarang2 = input.next();
         System.out.println("Masukkan Harga Barang:");
         double hargaBrang2 = input.nextDouble();

         System.out.println("==================");
         System.out.println("Barang yang dilabeli:"+namaBarang1 );
         System.out.println("Harga :"+hargaBarang1 );

     System.out.println("Barang yang dilabeli"+namaBarang2);  
     System.out.println("Harga"+hargaBrang2);   
         

    }

    
}
