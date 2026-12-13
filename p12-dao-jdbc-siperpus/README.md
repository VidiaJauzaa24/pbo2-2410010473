## Jawaban Eksperimen Praktikum 6

1. Tambah buku, tutup, lalu jalankan lagi: buku yang ditambahkan tetap ada karena tersimpan di MySQL. Di Pertemuan 10, data itu hilang karena hanya disimpan di memori (List).
2. Hapus PBO-001: ditolak karena buku itu punya riwayat peminjaman, sehingga dilindungi foreign key. Pesannya berasal dari BukuDaoJdbc.hapus(), yang menangkap SQLIntegrityConstraintViolationException dan membungkusnya menjadi DataAksesException. Controller lalu menampilkannya lewat jalankan().
3. MySQL di-stop, lalu klik Cari: muncul pesan "Data buku gagal dibaca." dengan detail Communications link failure. Aplikasi tidak tertutup.
4. UPDATE lewat HeidiSQL, lalu klik Cari: tabel langsung berubah karena setiap klik Cari menjalankan SELECT baru ke database.
5. Kembali ke BukuDaoMemori.denganContoh(): aplikasi tetap berjalan walaupun MySQL mati, karena data diambil dari memori. Namun, perubahan data hilang saat aplikasi ditutup.

## Deklarasi AI

Saya memakai AI **Claude (Anthropic)** sebagai alat bantu dalam pengerjaan Tugas 12 - Integrasi GUI dan Database dengan DAO, memahami langkah-langkah praktikum dan membantu penulisan dan penjelasan kode program
