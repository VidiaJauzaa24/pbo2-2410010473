# P11 - Akses Database dengan JDBC

**Mata Kuliah:** Pemrograman Berbasis Objek 2 (TIF1508)
**Pertemuan:** 11 - Akses Database dengan JDBC
**Nama:** Vidia Jauzaa Shadidah
**NPM:** 2410010473

Proyek konsol `p11-jdbc-dasar` (package `id.ac.uniska.pbo2.p11`): koneksi ke MySQL dengan JDBC, CRUD dengan `PreparedStatement` dan try-with-resources, dan konfigurasi koneksi di luar kode.

| File | Keterangan |
|---|---|
| `KoneksiDatabase.java` | Membuka koneksi dengan alamat, user, dan kata sandi dari `config.properties` |
| `UjiKoneksi.java` | Menguji koneksi ke MySQL |
| `CrudBukuKonsol.java` | CRUD tabel `buku` |
| `DemoSqlInjection.java` | Perbandingan penggabungan String dan `PreparedStatement` |
| `CrudAnggotaKonsol.java` | Latihan mandiri: CRUD tabel `anggota` |
| `config.example.properties` | Contoh konfigurasi. `config.properties` asli tidak diunggah karena tercantum di `.gitignore` |

## Keluaran CrudAnggotaKonsol

![Keluaran CrudAnggotaKonsol](keluaran-crud-anggota1.png)
![Keluaran CrudAnggotaKonsol](keluaran-crud-anggota2.png)

Anggota uji (NPM 2410099999) ditambahkan, dicari, diubah emailnya, lalu dihapus lagi. Daftar anggota sebelum dan sesudahnya sama-sama berisi enam anggota.

## Jawaban Eksperimen Praktikum 6

**Eksperimen 1: MySQL dimatikan lewat Laragon, lalu menjalankan `UjiKoneksi`**

Muncul pesan `Koneksi gagal: Communications link failure`, dengan keterangan bahwa driver belum menerima paket dari server. MySQL sedang mati sehingga tidak ada server yang menerima koneksi di localhost:3306. `DriverManager.getConnection` melempar `SQLException`, dan blok `catch` di `UjiKoneksi` menangkapnya sehingga program mencetak pesan, bukan berhenti dengan stack trace.

**Eksperimen 2: `config.properties` diganti nama menjadi `config.txt`**

Muncul `java.lang.IllegalStateException: File config.properties tidak ditemukan. Salin config.example.properties menjadi config.properties.` Exception dilempar dari method `bacaKonfigurasi()` di `KoneksiDatabase`, yang dipanggil oleh `buka()`, lalu oleh `main` di `UjiKoneksi`. Method itu memeriksa `Files.exists` sebelum membaca berkas. Karena `UjiKoneksi` hanya menangkap `SQLException`, exception ini tidak tertangkap dan program berhenti dengan stack trace.

**Eksperimen 3: kode `PBO-101` diubah menjadi `PBO-001`**

INSERT ditolak dengan `java.sql.SQLIntegrityConstraintViolationException: Duplicate entry 'PBO-001' for key 'buku.kode'`. Constraint yang bekerja adalah `UNIQUE` pada kolom `kode` di tabel `buku`. Kode PBO-001 sudah dimiliki buku "Core Java Fundamentals", sehingga MySQL menolak baris kedua dengan kode yang sama dan data tidak berubah.

**Eksperimen 4: baris `ps.setString(1, "%" + kata + "%")` di `cariJudul` dihapus**

Muncul `java.sql.SQLException: No value specified for parameter 1`. Tanda `?` pada `judul LIKE ?` belum diberi nilai sehingga `executeQuery()` tidak dapat dijalankan. Setiap parameter wajib diisi lewat `setString`, `setInt`, dan sejenisnya. Program juga berhenti sebelum `hapus(id)`, sehingga buku PBO-101 tertinggal di database dan saya hapus manual lewat HeidiSQL.

## Latihan Mandiri: Menghapus Anggota 2410010001

MySQL menolak penghapusan dengan pesan `Cannot delete or update a parent row: a foreign key constraint fails (pbo2_perpustakaan.peminjaman, CONSTRAINT fk_peminjaman_anggota FOREIGN KEY (anggota_id) REFERENCES anggota (id))`. Anggota ini masih tercatat di tabel `peminjaman` melalui foreign key `anggota_id`. Karena masih ada baris yang menunjuknya, MySQL menolak penghapusan agar data peminjaman tidak kehilangan anggotanya. Anggota baru dapat dihapus setelah semua data peminjamannya dihapus lebih dulu.

## Deklarasi Penggunaan AI

Saya menggunakan **Claude (Anthropic)** untuk memahami langkah pengerjaan berdasarkan modul, membantu menyusun kode dan menyesuaikannya dengan proyek saya, serta menjelaskan pesan kesalahan. Seluruh kode saya jalankan dan uji sendiri, dan hasil percobaan yang dilaporkan berasal dari jendela Output di komputer saya.
