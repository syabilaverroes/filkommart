import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.Scanner;

public class filkommart255150407111025 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Random rand = new Random();
        int receiptNumber = 100000 + rand.nextInt(900000);
        int orderId = 100 + rand.nextInt(900);
        LocalDateTime sekarang = LocalDateTime.now();
        DateTimeFormatter date = DateTimeFormatter.ofPattern("dd MMMM yyyy");
        DateTimeFormatter hour = DateTimeFormatter.ofPattern("HH.mm");

        String namaBarang[] = new String[4];
        int hargaBarang[] = new int[4];
        int jumlahPerItem[] = new int[4];

        int subTotal = 0;

        for (int i = 0; i < namaBarang.length; i++) {
            System.out.print("Nama barang " + (i + 1) + ": ");
            namaBarang[i] = input.nextLine();

            System.out.print("Jumlah pembelian " + namaBarang[i] + ": ");
            jumlahPerItem[i] = input.nextInt();

            System.out.print("Harga satuan " + namaBarang[i] + ": ");
            hargaBarang[i] = input.nextInt();
            subTotal += jumlahPerItem[i] * hargaBarang[i];

            input.nextLine();
        }

        System.out.print("Diskon (%): ");
        double diskon = input.nextInt();
        double hargaDiskon = subTotal * (diskon / 100);
        double total = subTotal - hargaDiskon;

        input.nextLine();
        System.out.print("Nama Kasir: ");
        String namaKasir = input.nextLine();

        System.out.print("Jumlah Bayar: ");
        int jumlahBayar = input.nextInt();

        while (jumlahBayar < total) {
            System.out.println("Jumlah uang yang dibayarkan kurang " + (int) (total - jumlahBayar));
            System.out.print("Silahkan inputkan kembali sesuai atau diatas total belanja: ");
            jumlahBayar = input.nextInt();
        }

        double kembali = jumlahBayar - total;

        System.out.printf("%36s %n", "Muhammad Syabil Averroes");
        System.out.printf("%38s %n", "255150407111025");
        System.out.printf("%-28s %21s %n", sekarang.format(date), sekarang.format(hour));
        System.out.printf("%-14s : %33d %n", "Receipt Number", receiptNumber);
        System.out.printf("%-14s : %33s %n", "Order Id", "MA" + orderId);
        System.out.printf("%-14s : %33s %n", "Collected By", namaKasir);
        System.out.println("==================================================");
        for (int i = 0; i < jumlahPerItem.length; i++) {
            System.out.println(namaBarang[i]);
            System.out.printf("%-4s %10s %34d %n", jumlahPerItem[i] + "x", "@" + hargaBarang[i],
                    (hargaBarang[i] * jumlahPerItem[i]));
        }
        System.out.println("==================================================");
        System.out.printf("%-14s %35s %n", "Subtotal", "RP. " + subTotal);
        System.out.println("Diskon");
        System.out.printf("%-14s %35s %n", (int) diskon + "%", "- RP. " + (int) hargaDiskon);
        System.out.println("==================================================");
        System.out.printf("%-14s %35s %n", "Total", "RP. " + (int) total);
        System.out.printf("%-14s %35s %n", "Bayar", "RP. " + jumlahBayar);
        System.out.println("==================================================");
        System.out.printf("%-14s %35s %n", "Kembali", "- RP. " + (int) kembali);
        System.out.println("==================================================");
        System.out.printf("%40s %n", "Terimakasih Telah Berbelanja di");
        System.out.printf("%30s %n", "Muhammad Syabil Averroes");
        String nama = "syobil";
        input.close();
    }
}
