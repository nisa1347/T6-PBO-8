/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor6;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("==================================");
        System.out.println("   PROGRAM RATA-RATA BILANGAN");
        System.out.println("==================================");
        
        int[] bilangan = null;
        boolean inputValid = false;
        
        while (!inputValid) {
            try {
                System.out.print("Masukkan jumlah bilangan: ");
                int jumlah = scanner.nextInt();
                
                if (jumlah <= 0) {
                    System.out.println("Error: Jumlah bilangan harus lebih dari 0!\n");
                    continue;
                }
                
                bilangan = new int[jumlah];
                inputValid = true;
                
            } catch (InputMismatchException e) {
                System.out.println("Error: Input harus berupa bilangan bulat!\n");
                scanner.nextLine(); 
            }
        }
        
        System.out.println("\nMasukkan " + bilangan.length + " bilangan:");
        
        for (int i = 0; i < bilangan.length; i++) {
            boolean angkaValid = false;
            
            while (!angkaValid) {
                try {
                    System.out.print("Bilangan ke-" + (i + 1) + ": ");
                    bilangan[i] = scanner.nextInt();
                    angkaValid = true;
                    
                } catch (InputMismatchException e) {
                    System.out.println("Error: Input harus berupa bilangan bulat!");
                    scanner.nextLine(); 
                }
            }
        }
        
        hitungDanTampilkanHasil(bilangan);
        
        scanner.close();
    }
    
    public static void hitungDanTampilkanHasil(int[] arr) {
        if (arr == null || arr.length == 0) {
            System.out.println("Tidak ada data untuk dihitung!");
            return;
        }
        
        int jumlah = 0;
        int max = arr[0];
        int min = arr[0];
        
        for (int num : arr) {
            jumlah += num;
            if (num > max) max = num;
            if (num < min) min = num;
        }
        
        double rataRata = (double) jumlah / arr.length;
        
        System.out.println("\n================================");
        System.out.println("              HASIL");
        System.out.println("==================================");
        
        System.out.print("Bilangan yang diinput: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        
        System.out.println("\n\nJumlah bilangan  : " + arr.length);
        System.out.println("Total jumlah     : " + jumlah);
        System.out.println("Nilai tertinggi  : " + max);
        System.out.println("Nilai terendah   : " + min);
        System.out.printf("Rata-rata        : %.2f\n", rataRata);
        
        System.out.print("\nDetail perhitungan:");
        System.out.print("(" + arr[0]);
        for (int i = 1; i < arr.length; i++) {
            System.out.print("+ " + arr[i]);
        }
        System.out.println(") / " + arr.length + " = " + rataRata);
    }
}
