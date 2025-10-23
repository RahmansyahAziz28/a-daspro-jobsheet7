package jobsheet7;

import java.util.Scanner;

public class Tugas2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int jenis, durasi, total = 0;

        
        do {
            System.out.println("Masukkan jenis kendaraan: \n1. Mobil\n2. Motor\n2. keluar");
            jenis = input.nextInt();

            if (jenis == 1 || jenis == 2) {
                System.out.print("Masukkan durasi sewa (dalam jam): ");
                durasi = input.nextInt();

                if (durasi > 5) {
                    total += 12500;
                } else {
                    if (jenis == 1) {
                        total += durasi * 3000;
                    } else if (jenis == 2) {
                        total += durasi * 2000;
                    }
                }
                
                System.out.println("Total biaya sewa: " + total);
            }
        } while (jenis != 0);
    }
}
