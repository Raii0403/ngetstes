# Manajemen Tugas Harian

Program ini dibuat sebagai bagian dari **Tugas 3 Modul 2** dan **Tugas 2 Modul 3** mata kuliah **Pemrograman Lanjut** di Universitas Muhammadiyah Malang.

## 📌 Deskripsi
Aplikasi sederhana untuk membantu pengguna mengelola tugas harian dengan fitur:
- Menambahkan tugas beserta **judul** dan **deadline**
- Menyimpan data tugas ke file `tasks.txt` secara otomatis
- Memuat kembali tugas yang tersimpan saat program dijalankan ulang
- Menampilkan daftar tugas dalam format yang rapi

Data disimpan secara permanen menggunakan **file teks**, sehingga tidak hilang setelah program ditutup.

## 🛠️ Cara Menjalankan
1. Pastikan **JDK 11 atau lebih tinggi** sudah terinstal
2. Buka proyek ini di **IntelliJ IDEA**
3. Jalankan file `MainApp.java`
4. Ikuti instruksi pada konsol:
    - Masukkan judul tugas
    - Masukkan deadline (format bebas, contoh: `2025-10-25`)
    - Ketik `selesai` untuk mengakhiri input dan melihat daftar tugas

## 📁 Struktur Proyek
src/
├── MainApp.java # Titik masuk program
├── DailyTask.java # Kelas untuk merepresentasikan satu tugas
└── TaskDisplayable.java # Interface untuk standarisasi tampilan tugas


## 📚 Dokumentasi
- Setiap kelas dan method telah dilengkapi **JavaDoc** sesuai standar
- Untuk melihat dokumentasi HTML, jalankan perintah berikut di terminal:
  ```bash
  javadoc -d docs src/*.java