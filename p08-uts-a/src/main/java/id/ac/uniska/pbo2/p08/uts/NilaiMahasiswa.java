// Nama : Vidia Jauzaa Shadidah
// NPM  : 2410010473
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p08.uts;
/**
 *
 * @author User
 */
public class NilaiMahasiswa {
    private final String npm;
    private final String nama;
    private final int tugas;
    private final int uts;
    private final int uas;

    public NilaiMahasiswa(String npm, String nama, int tugas, int uts, int uas) {
        this.npm = npm;
        this.nama = nama;
        this.tugas = tugas;
        this.uts = uts;
        this.uas = uas;
    }

    public String getNpm() { return npm; }
    public String getNama() { return nama; }
    public int getTugas() { return tugas; }
    public int getUts() { return uts; }
    public int getUas() { return uas; }

    // Skala x100: 30% tugas + 30% UTS + 40% UAS
    public int getTotalSkala100() {
        return tugas * 30 + uts * 30 + uas * 40;
    }

    public double hitungNilaiAkhir() {
        return getTotalSkala100() / 100.0;
    }

    public String tentukanHuruf() {
        int total = getTotalSkala100();
        if (total >= 8000) return "A";
        if (total >= 7500) return "B+";
        if (total >= 7000) return "B";
        if (total >= 6500) return "C+";
        if (total >= 6000) return "C";
        if (total >= 4000) return "D";
        return "E";
    }
}