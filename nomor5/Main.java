/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor5;

import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== PROGRAM PENJUMLAHAN MATRIKS ===");
        
        System.out.print("Masukkan jumlah baris: ");
        int baris = scanner.nextInt();
        
        System.out.print("Masukkan jumlah kolom: ");
        int kolom = scanner.nextInt();
        
        int[][] matriksA = new int[baris][kolom];
        int[][] matriksB = new int[baris][kolom];
        int[][] hasil = new int[baris][kolom];
        
        System.out.println("\n=== INPUT ELEMEN MATRIKS A ===");
        inputMatriks(scanner, matriksA, "A");
        
        System.out.println("\n=== INPUT ELEMEN MATRIKS B ===");
        inputMatriks(scanner, matriksB, "B");
        
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                hasil[i][j] = matriksA[i][j] + matriksB[i][j];
            }
        }
        
        System.out.println("\n=== HASIL PENJUMLAHAN MATRIKS ===");
        tampilkanMatriks(matriksA, "Matriks A");
        System.out.println("+");
        tampilkanMatriks(matriksB, "Matriks B");
        System.out.println("=");
        tampilkanMatriks(hasil, "Hasil (A + B)");
        
        scanner.close();
    }
    
    public static void inputMatriks(Scanner scanner, int[][] matriks, String nama) {
        for (int i = 0; i < matriks.length; i++) {
            for (int j = 0; j < matriks[i].length; j++) {
                System.out.printf("Masukkan elemen %s[%d][%d]: ", nama, i, j);
                matriks[i][j] = scanner.nextInt();
            }
        }
    }
    
    public static void tampilkanMatriks(int[][] matriks, String judul) {
        System.out.println(judul + ":");
        for (int i = 0; i < matriks.length; i++) {
            System.out.print("| ");
            for (int j = 0; j < matriks[i].length; j++) {
                System.out.printf("%3d ", matriks[i][j]);
            }
            System.out.println("|");
        }
        System.out.println();
    }
}
