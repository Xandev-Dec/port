# Port Tracker Android

Aplikasi Android sederhana untuk memeriksa koneksi TCP ke 12 port umum pada **satu hostname/IP setiap kali**.

## Batas penggunaan
Gunakan hanya pada website, server, atau perangkat jaringan milik Anda atau yang Anda punya izin tertulis untuk uji. Aplikasi ini tidak melakukan pemindaian rentang IP, pemindaian tersembunyi, eksploitasi, atau login ke layanan.

Status `CLOSED / FILTERED` berarti koneksi tidak berhasil dalam batas waktu; aplikasi tidak dapat membedakan secara pasti apakah port tertutup atau diblokir firewall.

## Build melalui GitHub dari Android
1. Ekstrak ZIP proyek.
2. Unggah isi folder proyek ke root repository.
3. Di repository GitHub, buka tab **Actions**.
4. Pilih workflow **Build Port Tracker APK** lalu tekan **Run workflow**.
5. Tunggu sampai workflow selesai dengan tanda hijau.
6. Buka hasil run, cari bagian **Artifacts**, lalu unduh `PortTracker-debug-apk`.
7. Ekstrak file ZIP artifact dan pasang `app-debug.apk` di Android.

## Cara menggunakan
1. Buka Port Tracker.
2. Masukkan satu hostname (mis. `example.com`) atau IP perangkat milik sendiri (mis. `192.168.1.10`).
3. Tekan **MULAI CEK PORT**.
4. Hasil menampilkan alamat IP dan status port umum.

Pemindaian jaringan lokal hanya akan berhasil jika HP dan perangkat target berada di jaringan yang sama dan router mengizinkan koneksi tersebut. Beberapa website juga memblokir koneksi langsung atau membatasi port.

## Catatan
- Ini adalah APK debug untuk pengujian, bukan rilis Play Store.
- Pemeriksaan berjalan dari koneksi internet HP; hasilnya bukan pemantauan server 24/7.
- Jangan gunakan pada target pihak lain tanpa izin.
