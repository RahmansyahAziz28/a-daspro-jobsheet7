package jobsheet7;

import java.util.Scanner;

public class SiakadFor23 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double tertinggi = 0, terendah = 100, nilai;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + i + ": ");
            nilai = input.nextDouble();
            System.out.println(nilai <= 60 ? "Mahasiswa ke-" + i + " tidak lulus." : "Mahasiswa ke-" + i + " lulus.");

            if (nilai > tertinggi) {
                tertinggi = nilai;
            }
            if (nilai < terendah) {
                terendah = nilai;
            }
        }

        System.out.println("Nilai tertinggi adalah: " + tertinggi);
        System.out.println("Nilai terendah adalah: " + terendah);
    }
}
