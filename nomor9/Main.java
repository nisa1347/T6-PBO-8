/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor9;


public class Main {
    
    public static void main(String[] args) {
        int[] age = {12, 4, 5, 2, 6};
        
        System.out.println("==================================");
        System.out.println("      DUA MACAM PERULANGAN ARRAY");
        System.out.println("==================================");
        
        System.out.println("\n1. PERULANGAN FOR BIASA:");
        System.out.println("-----------------------");
        for (int i = 0; i < age.length; i++) {
            System.out.println("Index [" + i + "] = " + age[i]);
        }
        
        System.out.println("\n2. PERULANGAN FOR-EACH:");
        System.out.println("----------------------");
        int counter = 0;
        for (int nilai : age) {
            System.out.println("Element " + counter + " = " + nilai);
            counter++;
        }
        
        System.out.println("\n3. PERULANGAN WHILE:");
        System.out.println("-------------------");
        int i = 0;
        while (i < age.length) {
            System.out.println("age[" + i + "] = " + age[i]);
            i++;
        }
        
        System.out.println("\n4. PERULANGAN DO-WHILE:");
        System.out.println("----------------------");
        int j = 0;
        do {
            System.out.println("Index " + j + " → Nilai: " + age[j]);
            j++;
        } while (j < age.length);
        
        System.out.println("\nINFORMASI ARRAY:");
        System.out.println("Panjang array: " + age.length);
        System.out.print("Isi array: ");
        for (int k = 0; k < age.length; k++) {
            System.out.print(age[k]);
            if (k < age.length - 1) {
                System.out.print(", ");
            }
        }
    }
}
