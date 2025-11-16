/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor7;

class ThreadPewaris extends Thread {
    private String namaThread;
    private int jumlahIterasi;
    
    public ThreadPewaris(String nama, int iterasi) {
        this.namaThread = nama;
        this.jumlahIterasi = iterasi;
    }
    
    @Override
    public void run() {
        System.out.println("Thread '" + namaThread + "' mulai berjalan...");
        
        try {
            for (int i = 1; i <= jumlahIterasi; i++) {
                System.out.println(namaThread + " - Iterasi ke: " + i);
                
                Thread.sleep(1000); 
                
                if (i == 5 && namaThread.equals("Thread-Cepat")) {
                    System.out.println(namaThread + " selesai lebih awal!");
                    break;
                }
            }
        } catch (InterruptedException e) {
            System.out.println(namaThread + " di-interrupt!");
        }
        
        System.out.println("Thread '" + namaThread + "' selesai.");
    }
}

public class Main {
    
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("      DEMO THREAD DENGAN INHERITANCE     ");
        System.out.println("==========================================");
        
        System.out.println("Main thread mulai berjalan...");
        System.out.println("Nama main thread: " + Thread.currentThread().getName());
        System.out.println("ID main thread: " + Thread.currentThread().getId());
        
        ThreadPewaris thread1 = new ThreadPewaris("Thread-Cepat", 3);
        ThreadPewaris thread2 = new ThreadPewaris("Thread-Sedang", 5);
        ThreadPewaris thread3 = new ThreadPewaris("Thread-Lambat", 7);
        
        System.out.println("\nInformasi thread sebelum di-start:");
        System.out.println("Thread1 - Nama: " + thread1.getName() + ", Status: " + thread1.getState());
        System.out.println("Thread2 - Nama: " + thread2.getName() + ", Status: " + thread2.getState());
        System.out.println("Thread3 - Nama: " + thread3.getName() + ", Status: " + thread3.getState());
        
        System.out.println("\nMemulai semua thread...");
        thread1.start();
        thread2.start();
        thread3.start();
        
        try {
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread di-interrupt!");
        }
        
        System.out.println("\nSemua thread telah selesai.");
        System.out.println("Main thread selesai.");
    }
}
