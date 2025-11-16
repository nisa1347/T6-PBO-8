/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nomor1;


public class PBOarray {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[] angka1 = {1, 2, 3, 4, 5};
        
        System.out.println("===Variasi 1===");
        System.out.println("Array langsung: ");
        for(int i = 0; i < angka1.length; i++){
            System.out.println("Index " + i + ": " + angka1[i]);
        }
        
        int[] angka2 = new int[6];
        angka2[0] = 10;
        angka2[1] = 20;
        angka2[2] = 30;
        angka2[3] = 40;
        angka2[4] = 50;
        
        System.out.println("\n=== Variasi 2===");
        System.out.println("Deklarasi kemudian inisialisasi: ");
        for(int angka : angka2){
            System.out.println("Nilai: " + angka);
        }
        
        int[] angka3 = new int[]{5, 10, 13, 20, 35};
        
        System.out.println("\n===Variasi 3===");
        System.out.println("Dengan keyword new: ");
        for(int i = 0; i < angka3.length; i++){
            System.out.println("Elemen " + i + ": " + angka3[i]);
        }
        
        System.out.println("\n===Informasi array===");
        System.out.println("Panjang angka1: " + angka1.length);
        System.out.println("Panjang angka2: " + angka2.length);
        System.out.println("Panjang angka3: " + angka3.length);
    }
    
}
