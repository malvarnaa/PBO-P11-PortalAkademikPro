/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Asus
 */
public class Mahasiswa {
    private final String nim, nama, kodeProdi, namaProdi;
    private final int angkatan;
    public Mahasiswa(String nim, String nama, String kodeProdi, String namaProdi, int angkatan) {
        this.nim = nim; this.nama = nama;
        this.kodeProdi = kodeProdi; this.namaProdi = namaProdi;
        this.angkatan = angkatan;
    }
    public String getNim()       { return nim; }
    public String getNama()      { return nama; }
    public String getKodeProdi() { return kodeProdi; }
    public String getNamaProdi() { return namaProdi; }
    public int    getAngkatan()  { return angkatan; }
}


