import java.util.Scanner;

public class studikasus3d {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] daftarBarang = {"Beras", "Gula", "Minyak Goreng", "Sabun", "Telur"};
        double[] hargaBarang = {55000, 10000, 56000, 15000, 2500};

        System.out.println("=== Selamat Datang di Filkom Mart ===");
        System.out.print("Jumlah barang yang dibeli? ");
        int jumlahJenisBarang = scanner.nextInt();
        scanner.nextLine();
        String[] namaBarang = new String[jumlahJenisBarang];
        int[] jumlahBarang = new int[jumlahJenisBarang];

        for (int a = 0; a < jumlahJenisBarang; a++) {
            System.out.print("Nama Barang " + (a + 1) + " : ");
            namaBarang[a] = scanner.nextLine();

            System.out.print("Jumlah Barang " + (a + 1) + " : ");
            jumlahBarang[a] = scanner.nextInt();
            scanner.nextLine();
        }

        System.out.println("\n=== STRUK PEMBELIAN ===");
        double totalBayar = 0;

        for (int a = 0; a < jumlahJenisBarang; a++) {
            String nama = namaBarang[a];
            int qty = jumlahBarang[a];
            double hargaSatuan = 0;
            boolean ditemukan = false;

            for (int b = 0; b < daftarBarang.length; b++) {
                if (daftarBarang[b].equalsIgnoreCase(nama)) {
                    hargaSatuan = hargaBarang[b];
                    ditemukan = true;
                    break;
                }
            }

            if (ditemukan) {
                double subtotal = hargaSatuan * qty;
                totalBayar += subtotal;
                System.out.printf("%-15s x %2d = Rp%,.0f\n", nama, qty, subtotal);
            } else {
                System.out.println("Barang '" + nama + "' tidak ditemukan di daftar harga.");
            }
        }

        System.out.println("========================");
        System.out.printf("Total Bayar        : Rp%,.0f\n", totalBayar);
        System.out.println("Terima kasih telah berbelanja di Filkom Mart!");

        scanner.close();
}
}