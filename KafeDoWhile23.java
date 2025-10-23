package jobsheet7;

import java.util.Scanner;

public class KafeDoWhile23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int kopi = 0, teh = 0, roti = 0, hargaKopi = 12_000, hargaTeh = 7000, hargaRoti = 20000, totalHarga;

        do {
            System.out.print("Masukkan nama pelanggan (ketik batal untuk keluar) : ");
            String namaPelanggan = sc.nextLine();

            if (namaPelanggan.equalsIgnoreCase("batal")) {
                System.out.println("Transaksi dibatalkan.");
                break;
            }

            System.out.println("1. Kopi - " + hargaKopi);
            System.out.println("2. Teh - " + hargaTeh);
            System.out.println("3. Roti - " + hargaRoti);

            System.out.print("Jumlah kopi: ");
            kopi = sc.nextInt();
            System.out.print("Jumlah teh: ");
            teh = sc.nextInt();
            System.out.print("Jumlah roti: ");
            roti = sc.nextInt();

            totalHarga = (kopi * hargaKopi) + (teh * hargaTeh) + (roti * hargaRoti);
            System.out.println("Total harga untuk " + namaPelanggan + " adalah: " + totalHarga);
            sc.nextLine();
        } while (true);
    }
}
