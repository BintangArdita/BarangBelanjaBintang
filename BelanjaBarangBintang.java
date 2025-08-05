import java.util.Scanner;

public class BelanjaBarangBintang {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Nama Barang1");
        String namabarang1 = input.nextLine();
        System.out.println("Harga Barang1");
        double hargabarang1 = input.nextDouble();
        System.out.println("Nama Barang2");
        String namabarang2 = input.next();
        System.out.println("Harga Barang2");
        double hargabarang2 = input.nextDouble();


    System.out.println("Nama Barang1 "+namabarang1);
    System.out.println("HargaBarang1 "+hargabarang1);
    System.out.println("Nama Barang2 "+namabarang2);
    System.out.println("Harga Barang2 "+hargabarang2);

    }
}
