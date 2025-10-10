package jobsheet5;

import java.util.Scanner;

public class ifCetakKRS23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("--- Cetak KRS Siakad ---");
        System.out.print("Apakah UKT Sudah Lunas (true/false): ");
        boolean uktLunas = sc.nextBoolean();
        if (uktLunas) {
            System.out.println("Pembayaran UKT terverivikasi");
            System.out.print("Silahkan cetak UKT dan minta tanda tangan DPA");
        } else 
            System.out.println("Registrasi ditolak. Silakan lunasi UKT terlebih dahulu");
        }
    }
}
