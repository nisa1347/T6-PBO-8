/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor2;


public class Main {
    
    public static void main(String[] args) {
        
        String[] mobil = {"Tesla", "Suzuki", "Civic", "Mazda", "BMM"};
        
        System.out.println("=== ARRAY SEBELUM DIUBAH ===");
        tampilkanArray(mobil);
        
        System.out.println("\n=== MENGUBAH NILAI 'Suzuki' ===");
        boolean ditemukan = false;
        
        for (int i = 0; i < mobil.length; i++) {
            if (mobil[i].equals("Suzuki")) {
                System.out.println("Nilai 'Suzuki' ditemukan pada indeks: " + i);
                
                mobil[i] = "Honda";
                System.out.println("Nilai pada indeks " + i + " diubah menjadi: " + mobil[i]);
                ditemukan = true;
                break;
            }
        }
        if (!ditemukan) {
            System.out.println("Nilai 'Suzuki' tidak ditemukan dalam array!");
        }
        
        System.out.println("\n=== ARRAY SETELAH DIUBAH ===");
        tampilkanArray(mobil);
        
        System.out.println("\n=== DETAIL SETIAP INDEKS ===");
        for (int i = 0; i < mobil.length; i++) {
            System.out.println("Indeks " + i + ": " + mobil[i]);
        }
    }
        public static void tampilkanArray(String[] arr) {
            for (int i = 0; i < arr.length; i++) {
            System.out.println("mobil[" + i + "] = " + arr[i]);
            }
        }
}
