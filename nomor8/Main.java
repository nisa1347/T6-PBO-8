/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor8;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class ThreadBanyak extends Thread {
    private String namaThread;
    private int id;
    private int jumlahTask;
    
    public ThreadBanyak(int id, String nama, int task) {
        this.id = id;
        this.namaThread = nama;
        this.jumlahTask = task;
        this.setName(nama); 
    }
    
    @Override
    public void run() {
        System.out.println("🟢 " + namaThread + " MULAI (ID: " + id + ") - Priority: " + getPriority());
        
        try {

            for (int i = 1; i <= jumlahTask; i++) {
                System.out.println(namaThread + " - Task " + i + "/" + jumlahTask + 
                                 " - State: " + getState());
                
                Thread.sleep(500 + (id * 100));
                
                if (isInterrupted()) {
                    System.out.println("🟡 " + namaThread + " di-interrupt!");
                    return;
                }
            }
            
            System.out.println("✅ " + namaThread + " SELESAI dengan sukses!");
            
        } catch (InterruptedException e) {
            System.out.println("🟡 " + namaThread + " di-interrupt selama eksekusi!");
        }
    }
}

public class Main {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("==================================");
        System.out.println("      PROGRAM MULTIPLE THREADS");
        System.out.println("==================================");
        
        System.out.print("Masukkan jumlah thread yang ingin dibuat: ");
        int jumlahThread = scanner.nextInt();
        
        System.out.print("Masukkan jumlah task per thread: ");
        int jumlahTask = scanner.nextInt();
        
        List<ThreadBanyak> threads = new ArrayList<>();
        
        System.out.println("\n Membuat " + jumlahThread + " thread...");
        
        for (int i = 1; i <= jumlahThread; i++) {
            String namaThread = "Thread-" + i;
            ThreadBanyak thread = new ThreadBanyak(i, namaThread, jumlahTask);

            if (i == 1) {
                thread.setPriority(Thread.MAX_PRIORITY);
            } else if (i == jumlahThread) {
                thread.setPriority(Thread.MIN_PRIORITY);
            } else {
                thread.setPriority(Thread.NORM_PRIORITY);
            }
            
            threads.add(thread);
        }
        
        System.out.println("\n INFORMASI THREAD SEBELUM START:");
        for (ThreadBanyak thread : threads) {
            System.out.println(thread.getName() + " - Priority: " + thread.getPriority() + 
                             " - State: " + thread.getState());
        }
        
        System.out.println("\n MEMULAI SEMUA THREAD...");
        for (ThreadBanyak thread : threads) {
            thread.start();
        }
        
        monitorThreads(threads);
        
        System.out.println("\n MENUNGGU SEMUA THREAD SELESAI...");
        for (ThreadBanyak thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                System.out.println("Main thread di-interrupt!");
            }
        }
        
        System.out.println("\n SEMUA THREAD TELAH SELESAI!");
        System.out.println("Total thread yang dibuat: " + threads.size());
        
        scanner.close();
    }
    
    public static void monitorThreads(List<ThreadBanyak> threads) {
        Thread monitor = new Thread(() -> {
            boolean adaYangBerjalan = true;
            
            while (adaYangBerjalan) {
                adaYangBerjalan = false;
                int running = 0;
                int finished = 0;
                
                System.out.print("\r Monitoring: ");
                for (ThreadBanyak thread : threads) {
                    if (thread.isAlive()) {
                        running++;
                        adaYangBerjalan = true;
                    } else {
                        finished++;
                    }
                }
                
                System.out.print("Running: " + running + " | Finished: " + finished + " | Total: " + threads.size());
                
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    break;
                }
            }
            System.out.println("\n");
        });
        
        monitor.setDaemon(true);
        monitor.start();
    }
}
