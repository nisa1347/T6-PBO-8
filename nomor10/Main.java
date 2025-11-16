/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor10;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        
        System.out.println("==================================");
        System.out.println("    DATA CAMPURAN BERBAGAI TIPE    ");
        System.out.println("==================================");
        
        System.out.println("\n1. MENGGUNAKAN OBJECT[] ARRAY:");
        System.out.println("------------------------------");
        
        Object[] dataArray = new Object[4];
        dataArray[0] = 19;          
        dataArray[1] = 0.2;         
        dataArray[2] = "C.Java";    
        dataArray[3] = true;        
        
        for (int i = 0; i < dataArray.length; i++) {
            System.out.println("Index [" + i + "]: " + dataArray[i] + 
                             " (Tipe: " + dataArray[i].getClass().getSimpleName() + ")");
        }
        
        System.out.println("\n2. MENGGUNAKAN ARRAYLIST<OBJECT>:");
        System.out.println("---------------------------------");
        
        List<Object> dataList = new ArrayList<>();
        dataList.add(19);           
        dataList.add(0.2);            
        dataList.add("C.Java");     
        dataList.add(true);         
        
        for (int i = 0; i < dataList.size(); i++) {
            Object item = dataList.get(i);
            System.out.println("Index [" + i + "]: " + item + 
                             " (Tipe: " + item.getClass().getSimpleName() + ")");
        }
        
        System.out.println("\n3. MENGGUNAKAN ARRAYLIST DENGAN INISIALISASI LANGSUNG:");
        System.out.println("-----------------------------------------------------");
        
        List<Object> dataCampuran = Arrays.asList(19, 0.2, "C.Java", true);
        
        int index = 0;
        for (Object data : dataCampuran) {
            System.out.println("Data " + (index + 1) + ": " + data + 
                             " Tipe: " + data.getClass().getSimpleName());
            index++;
        }
        
        System.out.println("\n AKSES INDIVIDUAL ELEMENTS:");
        System.out.println("Elemen 1 (Integer): " + dataCampuran.get(0));
        System.out.println("Elemen 2 (Double) : " + dataCampuran.get(1)); 
        System.out.println("Elemen 3 (String) : " + dataCampuran.get(2));
        System.out.println("Elemen 4 (Boolean): " + dataCampuran.get(3));
        
        System.out.println("\n KONVERSI TIPE DATA:");
        int nilaiInt = (Integer) dataCampuran.get(0);
        double nilaiDouble = (Double) dataCampuran.get(1);
        String nilaiString = (String) dataCampuran.get(2);
        boolean nilaiBoolean = (Boolean) dataCampuran.get(3);
        
        System.out.println("Integer + 10 = " + (nilaiInt + 10));
        System.out.println("Double x 5 = " + (nilaiDouble * 5));
        System.out.println("String length = " + nilaiString.length());
        System.out.println("Boolean negasi = " + !nilaiBoolean);
    }
}
