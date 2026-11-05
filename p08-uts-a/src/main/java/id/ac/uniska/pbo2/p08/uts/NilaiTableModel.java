// Nama : Vidia Jauzaa Shadidah
// NPM  : 2410010473
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p08.uts;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.table.AbstractTableModel;
/**
 *
 * @author User
 */
public class NilaiTableModel extends AbstractTableModel {
    private final String[] namaKolom = {"NPM", "Nama", "Tugas", "UTS", "UAS", "Akhir", "Huruf"};
    private final List<NilaiMahasiswa> daftar = new ArrayList<>();
    private static final Locale INDONESIA = Locale.forLanguageTag("id-ID");

    @Override
    public int getRowCount() { return daftar.size(); }

    @Override
    public int getColumnCount() { return namaKolom.length; }

    @Override
    public String getColumnName(int kolom) { return namaKolom[kolom]; }

    @Override
    public Object getValueAt(int baris, int kolom) {
        NilaiMahasiswa m = daftar.get(baris);
        switch (kolom) {
            case 0: return m.getNpm();
            case 1: return m.getNama();
            case 2: return m.getTugas();
            case 3: return m.getUts();
            case 4: return m.getUas();
            case 5: return String.format(INDONESIA, "%.2f", m.hitungNilaiAkhir());
            case 6: return m.tentukanHuruf();
            default: return "";
        }
    }

    public void tambah(NilaiMahasiswa m) {
        daftar.add(m);
        fireTableRowsInserted(daftar.size() - 1, daftar.size() - 1);
    }

    public boolean sudahAda(String npm) {
        for (NilaiMahasiswa m : daftar) {
            if (m.getNpm().equals(npm)) return true;
        }
        return false;
    }

    public int getJumlah() { return daftar.size(); }

    public double getRataRataAkhir() {
        if (daftar.isEmpty()) return 0;
        long total = 0;
        for (NilaiMahasiswa m : daftar) total += m.getTotalSkala100();
        return total / (100.0 * daftar.size());
    }

    public String formatAngka(double nilai) {
        return String.format(INDONESIA, "%.2f", nilai);
    }
}
