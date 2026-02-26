/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.praktikum_pbo_3;

/**
 *
 * @author Dell
 */
public class Praktikum_PBO_3 {
     private String nama;
     private int umur;
     
     public void Hewan (String nama, int umur) {
         this.nama = nama ;
         this.umur = umur;
     }
     public String getNama() {
         return nama;
     }
     public void setNama(String nama) {
         this.nama = nama;
     }
     public int getUmur() {
         return umur;
     }
     public void setUmur(int umur) {
         this.umur = umur;
     }
    void suara() {
        System.out.println("Hewan bersuara");
    }
    void info() {
        System.out.println("Nama:" + getNama() + ",Umur:" + getUmur());
    }
    
}
