package soal3;

import java.util.Scanner;

public class soalUKL5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan jumlah siswa: ");
        int jumlahSiswa = scanner.nextInt();
        
        double[] nilai = new double[jumlahSiswa];
        double total = 0;
        
        for (int i = 0; i < jumlahSiswa; i++) {
            System.out.print("Masukkan nilai siswa ke-" + (i+1) + ": ");
            nilai[i] = scanner.nextDouble();
            total += nilai[i];
        }
        
        double rataRata = total / jumlahSiswa;
        System.out.println("Rata-rata nilai ujian adalah " + rataRata);
        scanner.close();
    }
}