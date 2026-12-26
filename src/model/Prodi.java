/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Asus
 */
public class Prodi {
    private final String kodeProdi, namaProdi;
    public Prodi(String kode, String nama) {
        this.kodeProdi = kode; this.namaProdi = nama;
    }
    public String getKodeProdi() { return kodeProdi; }
    public String getNamaProdi() { return namaProdi; }
    @Override public String toString() { return kodeProdi + " - " + namaProdi; }
    
}
