# P10 - Class Diagram dan MVC: SiPerpus

**Mata Kuliah:** Pemrograman Berbasis Objek 2 (TIF1508)
**Pertemuan:** 10 - Class Diagram dan Struktur Proyek MVC
**Nama:** Vidia Jauzaa Shadidah
**NPM:** 2410010473

Aplikasi data buku dengan pola MVC. Paket `model` (`Buku`), `dao` (`BukuDao`), `dao.memori` (`BukuDaoMemori`), `view` (`PanelBuku`, `DialogBuku`, `JendelaBuku`, `BukuTableModel`), dan `controller` (`BukuController`). Perakitan dilakukan di `AplikasiBuku`.

## Jawaban Eksperimen Praktikum 6

**Eksperimen 1: DAO tanpa data contoh**
Tabel tampil kosong dengan tulisan "Menampilkan 0 buku", dan tombol Ubah dan Hapus nonaktif. Kelas yang perlu diubah hanya AplikasiBuku, satu baris. BukuController, PanelBuku, dan BukuDao tidak berubah karena hanya mengenal interface BukuDao, bukan cara data disimpan atau diisi.

**Eksperimen 2: kode ganda**
Setelah pesan "Kode PBO-001 sudah dipakai buku lain", dialog Tambah Buku muncul lagi dengan isian sebelumnya masih terisi, sehingga pengguna tidak perlu mengetik ulang. Ini terjadi karena method tambah() di BukuController memakai perulangan while (true) dan mengirim hasil isian sebelumnya sebagai buku awal pada pemanggilan view.tampilkanDialog. Pengecekan kode ganda ada di controller karena memerlukan dao.cariKode, sedangkan view tidak boleh memanggil DAO.

**Eksperimen 3: memindahkan `dao.hapus` ke view**
PanelBuku sekarang harus mengimpor id.ac.uniska.pbo2.siperpus.dao.BukuDao. Ini melanggar pola MVC karena view menjadi mengenal DAO dan cara data diakses, padahal aturan praktisnya view tidak memanggil DAO langsung. Akibatnya keputusan penghapusan ikut tercampur di tampilan, dan kalau penyimpanan diganti (misalnya MySQL), kelas tampilan ikut terpengaruh. Penghapusan seharusnya tetap di BukuController, dan view hanya menampilkan serta menyediakan getter.

**Eksperimen 4: method baru di interface**
Yang gagal dikompilasi adalah BukuDaoMemori, dengan pesan bahwa kelas itu tidak mengimplementasikan method abstract stokHabis(). Kelas yang implements sebuah interface wajib menulis isi semua method di dalamnya. BukuController dan PanelBuku tidak error karena hanya memakai method yang sudah ada dan tidak mengimplementasikan interface itu.

**Eksperimen 5: tombol Cetak tanpa event**
Tombol Cetak tampil tetapi tidak melakukan apa pun saat diklik karena belum ada listener. Agar berfungsi, kelas yang diubah adalah BukuController: ia memasang addActionListener pada tombol itu dan memutuskan aksi yang dijalankan. PanelBuku hanya perlu menyediakan getter (getCetakButton()) agar tombolnya dapat diakses. Aksi pencetakan tidak ditulis di PanelBuku karena view hanya menyusun komponen dan menampilkan data, sedangkan keputusan dan pemanggilan model adalah tugas controller.

## Deklarasi Penggunaan AI

Saya menggunakan **Claude (Anthropic)** untuk memahami langkah pengerjaan berdasarkan modul, membantu menyusun dan menyesuaikan kode dengan nama komponen pada proyek saya, serta menjelaskan kesalahan saat pembuatan. Seluruh kode saya jalankan dan uji sendiri, dan jawaban eksperimen berdasarkan hasil yang saya lihat pada aplikasi.
