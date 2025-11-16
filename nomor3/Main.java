/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor3;

import java.util.Scanner;
import java.util.Arrays;

public class Main {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah elemen array: ");
        int jumlah = input.nextInt();

        int[] data = new int[jumlah];

        System.out.println("Masukkan nilai elemen array:");
        for (int i = 0; i < jumlah; i++) {
            System.out.print("data[" + i + "] = ");
            data[i] = input.nextInt();
        }

        int max = data[0], min = data[0];
        int idxMax = 0, idxMin = 0;

        for (int i = 1; i < jumlah; i++) {
            if (data[i] > max) {
                max = data[i];
                idxMax = i;
            }
            if (data[i] < min) {
                min = data[i];
                idxMin = i;
            }
        }

        System.out.println("\nNilai terbesar: " + max + " pada indeks [" + idxMax + "]");
        System.out.println("Nilai terkecil: " + min + " pada indeks [" + idxMin + "]");

        int total = 0;
        for (int nilai : data) {
            total += nilai;
        }

        double rata = (double) total / jumlah;
        System.out.println("\nJumlah seluruh elemen: " + total);
        System.out.println("Rata-rata: " + rata);

        int jumlahGanjil = 0;
        for (int i = 1; i < jumlah; i += 2) {
            jumlahGanjil += data[i];
        }
        System.out.println("\nJumlah elemen berindeks ganjil: " + jumlahGanjil);

        int jumlahGenap = 0;
        for (int i = 0; i < jumlah; i += 2) {
            jumlahGenap += data[i];
        }
        System.out.println("Jumlah elemen berindeks genap: " + jumlahGenap);

        int hasilCek = jumlahGanjil + jumlahGenap;
        System.out.println("\nHasil penjumlahan langkah (e + f): " + hasilCek);

        if (hasilCek % 2 == 0) {
            System.out.println("Hasilnya adalah GENAP");
        } else {
            System.out.println("Hasilnya adalah GANJIL");
        }

        Arrays.sort(data);
        System.out.println("\nArray setelah diurutkan:");
        for (int i = 0; i < data.length; i++) {
            System.out.println("data[" + i + "] = " + data[i]);
        }
    }
}
