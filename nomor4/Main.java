/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor4;

import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlahMahasiswa = scanner.nextInt();
        scanner.nextLine(); 
        
        String[] nama = new String[jumlahMahasiswa];
        int[] nilai = new int[jumlahMahasiswa];
        String[] status = new String[jumlahMahasiswa];
        
        System.out.println("\n=== INPUT DATA MAHASISWA ===");
        for (int i = 0; i < jumlahMahasiswa; i++) {
            System.out.println("\nMahasiswa ke-" + (i + 1));
            System.out.print("Nama  : ");
            nama[i] = scanner.nextLine();
            
            System.out.print("Nilai : ");
            nilai[i] = scanner.nextInt();
            scanner.nextLine();
            
            if (nilai[i] > 50) {
                status[i] = "Lulus";
            } else {
                status[i] = "Tidak Lulus";
            }
        }
        
        tampilkanTabel(nama, nilai, status);
        
        scanner.close();
    }
    
    public static void tampilkanTabel(String[] nama, int[] nilai, String[] status) {
        System.out.println("\n");
        System.out.println("|     | Daftar Nilai Mahasiswa    |          |");
        System.out.println("| No  | Nama                      | Nilai    | Status        |");
        System.out.println("|-----|---------------------------|----------|---------------|");
        
        for (int i = 0; i < nama.length; i++) {
            System.out.printf("| %-3d | %-25s | %-8d | %-13s |\n", 
                            (i + 1), nama[i], nilai[i], status[i]);
        }
    }
}
