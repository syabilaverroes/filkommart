import java.util.Scanner;
public class mart255150407111025 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Masukkan Nama Anda: ");
        String nama = sc.nextLine();
        System.out.println("Masukkan NIM Anda: ");
        String nim = sc.nextLine();

        String[] daftarbarang = {"beras, gula, mminyak goreng, sabun, telur"};
        int[] hargabarang = {55000,10000,56000,15000,2500};

        System.out.print("\njumlah barang yang di beli? ");
        int jumlahjenis = sc.nextInt();
        sc.nextLine();


        System.out.println("nama barang 1: ");
        String namabarang1  = sc.nextLine();
        System.out.println("jumlah unit barang 1: ");
        int jumlah1 = sc.nextInt();
        System.out.println("harga satuan barang 1: ");
        double harga1 = sc.nextDouble();

        System.out.println("nama barang 2: ");
        String namabarang2  = sc.nextLine();
        System.out.println("jumlah unit barang 2: ");
        int jumlah2 = sc.nextInt();
        System.out.println("harga satuan barang 2: ");
        double harga2 = sc.nextDouble();

        System.out.println("nama barang 3: ");
        String namabarang3  = sc.nextLine();
        System.out.println("jumlah unit barang 3: ");
        int jumlah3 = sc.nextInt();
        System.out.println("harga satuan barang 3: ");
        double harga3 = sc.nextDouble();

        System.out.print("nama barang 4: ");
        String namabarang4  = sc.nextLine();
        System.out.print("jumlah unit barang 4: ");
        int jumlah4 = sc.nextInt();
        System.out.print("harga satuan barang 4: ");
        double harga4 = sc.nextDouble();

        double total1 = jumlah1*harga1;
        double total2 = jumlah2*harga2;
        double total3 = jumlah3*harga3;
        double total4 = jumlah4*harga4;

        double subtotal = total1 + total2 + total3 + total4;

        double diskon = 0;
        if (subtotal >= 500000) {
            diskon = 0.2;
        } else if (subtotal >= 100000) {
            diskon = 0.1;
        } else if (subtotal >= 50000) {
            diskon = 0.05;
        }

        double potongan = subtotal + diskon;
        double totalbayar = subtotal - potongan;

        System.out.print("jumlah uang yang dibayar : ");
        double bayar = sc.nextDouble();
        double kembalian = bayar - totalbayar;


        System.out.println("Muhammad Syabil Averroes : " + nama);
        System.out.println("255150407111025  : " + nim);
        System.out.println("\n==========STRUKTUR BELANJA==========");
        System.out.printf("%s %dx Rp%.0f = Rp%.0f\n", namabarang1, jumlah1, harga1, total1);
        System.out.printf("%s %dx Rp%.0f = Rp%.0f\n", namabarang2, jumlah2, harga2, total2);
        System.out.printf("%s %dx Rp%.0f = Rp%.0f\n", namabarang3, jumlah3, harga3, total3);
        System.out.printf("%s %dx Rp%.0f = Rp%.0f\n", namabarang4, jumlah4, harga4, total4);

        System.out.println("-----------------------------------");
        System.out.printf("subtotal\t : Rp%.0f\n", subtotal);
        System.out.printf("diskon\t     : Rp%.0f\n", diskon);
        System.out.printf("total bayar\t : Rp%.0f\n", totalbayar);
        System.out.printf("dibayar\t     : Rp%.0f\n", bayar);
        System.out.printf("kembalian\t : Rp%.0f\n", kembalian);
        System.out.println("===================================");
        System.out.println("Terimakasih Telah Berbelanja Di FILKOM-MART");

    }
}