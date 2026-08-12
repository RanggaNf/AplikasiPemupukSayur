<div align="center">

<img src="https://raw.githubusercontent.com/andreasbm/readme/master/assets/lines/colored.png" width="100%" />

# 🌱 AplikasiPemupukSayur

**Aplikasi Android Manajemen & Monitoring Pemupukan Sayuran**

Membantu petani menghitung dosis pupuk, menjadwalkan pemupukan, dan mencatat riwayat pemupukan secara praktis dari smartphone.

[![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Android Studio](https://img.shields.io/badge/Android_Studio-3DDC84?style=for-the-badge&logo=androidstudio&logoColor=white)](https://developer.android.com/studio)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)](https://developer.android.com/jetpack/compose)
[![Room](https://img.shields.io/badge/Room_Database-4285F4?style=for-the-badge&logo=sqlite&logoColor=white)](https://developer.android.com/training/data-storage/room)

</div>

---

## 📋 Deskripsi

**AplikasiPemupukSayur** adalah aplikasi Android yang dirancang untuk membantu petani dalam **manajemen dan monitoring pemupukan sayuran**. Aplikasi ini menyediakan kalkulator dosis pupuk berdasarkan jenis tanaman dan luas lahan, sistem penjadwalan pemupukan agar tidak terlewat, serta pencatatan riwayat pemupukan yang telah dilakukan.

Seluruh data disimpan secara lokal di perangkat menggunakan **Room Database**, sehingga aplikasi tetap dapat digunakan tanpa koneksi internet — cocok untuk digunakan langsung di lahan pertanian.

Project ini merupakan bagian dari portfolio pengembangan software oleh **Mohamad Rangga Nur Faizin**, yang mencakup berbagai bidang mulai dari *Android Development*, *Backend Engineering*, *Internet of Things (IoT)*, *Machine Learning*, hingga *Web Development*.

---

## ✨ Fitur Utama

| Fitur | Deskripsi |
|---|---|
| 🧮 **Kalkulator Dosis Pupuk** | Menghitung dosis pupuk sesuai jenis tanaman dan luas lahan |
| 📅 **Jadwal Pemupukan** | Penjadwalan pemupukan agar dilakukan tepat waktu |
| 📋 **Riwayat Pemupukan** | Pencatatan histori pemupukan yang telah dilakukan |
| 🔔 **Notifikasi Pengingat** | Pengingat otomatis saat jadwal pemupukan tiba |

---

## 🛠️ Teknologi yang Digunakan

**Aplikasi Android**
- 🟣 **Kotlin** — Bahasa pemrograman utama aplikasi Android
- 🤖 **Android Studio** — IDE resmi untuk pengembangan Android
- 🎨 **Jetpack Compose** — Toolkit modern untuk membangun UI secara deklaratif
- 🏗️ **MVVM Architecture** — Pola arsitektur untuk pemisahan logika UI dan data

**Data & Penyimpanan Lokal**
- 🗄️ **Room Database** — ORM untuk penyimpanan data lokal (jadwal, riwayat, dosis pupuk)
- 🔄 **Kotlin Coroutines & Flow** — Penanganan proses asynchronous dan aliran data reaktif
- 💉 **Hilt / Dagger** — Dependency injection untuk struktur kode yang lebih rapi

**Penjadwalan & Notifikasi**
- ⏰ **WorkManager** — Menjalankan tugas terjadwal untuk pengingat pemupukan
- 🔔 **Android Notification API** — Menampilkan notifikasi pengingat ke pengguna

**Tools & Development**
- 📦 **Gradle** — Build automation untuk project Android
- 🔧 **Git & GitHub** — Version control dan kolaborasi kode

---

## 📁 Struktur Project

```
AplikasiPemupukSayur/
├── app/                     # Source code aplikasi Android
│   ├── src/main/java/       # Kotlin source (UI Compose, ViewModel, Repository)
│   ├── src/main/res/        # Resource (drawable, string, tema)
│   └── src/main/AndroidManifest.xml
├── data/                      # Room Database (entity, DAO, database)
├── assets/                     # Asset (gambar, ikon, dll)
├── config/                      # Konfigurasi project
├── README.md                     # Dokumentasi project
└── .gitignore                     # File yang diabaikan Git
```

---

## 🚀 Cara Menjalankan

### Prasyarat

Pastikan tools berikut sudah terinstall di sistem Anda:

- [Android Studio](https://developer.android.com/studio) versi terbaru
- Perangkat Android atau emulator (min. Android 8.0)
- JDK 17 atau lebih baru

### Instalasi

```bash
# 1. Clone repository
git clone https://github.com/RanggaNf/AplikasiPemupukSayur.git
cd AplikasiPemupukSayur

# 2. Buka project menggunakan Android Studio
#    File > Open > pilih folder AplikasiPemupukSayur

# 3. Tunggu proses Gradle sync selesai
```

### Menjalankan

```bash
# Jalankan aplikasi dari Android Studio
# Klik tombol Run ▶ atau shortcut Shift+F10
```

---

## 📸 Screenshot

<img width="1672" height="941" alt="ChatGPT Image 12 Agu 2026, 10 04 25" src="https://github.com/user-attachments/assets/d1d1a423-e81d-42b3-a48c-66a8325afd1f" />


<div align="center">
  <img src="https://via.placeholder.com/800x400?text=AplikasiPemupukSayur" alt="AplikasiPemupukSayur Screenshot" width="600"/>
</div>

---

## 📊 Status Project

| Info | Detail |
|---|---|
| **Status** | ✅ Completed |
| **Kategori** | Aplikasi Android — Pertanian |
| **Periode** | 2024 – 2025 |

---

## 🤝 Kontribusi

Project ini adalah project personal untuk portfolio. Namun, jika Anda tertarik untuk berkontribusi atau memberikan saran, silakan ikuti langkah berikut:

1. **Fork** repository ini
2. Buat branch fitur baru
   ```bash
   git checkout -b fitur-keren
   ```
3. Commit perubahan Anda
   ```bash
   git commit -m "Menambahkan fitur keren"
   ```
4. Push ke branch Anda
   ```bash
   git push origin fitur-keren
   ```
5. Buat **Pull Request**

---

## 📝 Lisensi

Project ini dibuat untuk keperluan **portfolio** dan **pembelajaran**.

---

## 👤 Author

<div align="center">

<a href="https://github.com/RanggaNf">
  <img src="https://github.com/RanggaNf.png" width="100" style="border-radius: 50%;" alt="RanggaNf"/>
</a>

### Mohamad Rangga Nur Faizin

[![GitHub](https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/RanggaNf)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://linkedin.com/in/ranggfaziii)

🚀 Android Developer | IoT Engineer | Backend Developer | ML Enthusiast

</div>

---

<div align="center">

<img src="https://raw.githubusercontent.com/andreasbm/readme/master/assets/lines/colored.png" width="100%" />

⭐ **Jangan lupa beri bintang jika project ini bermanfaat!**

</div>
