# T5 Mobile - Api

## 👤 Identitas Mahasiswa
- Fitri Nufa Dastana
- F1D02310052

## 📱 Deskripsi Aplikasi
Aplikasi ini merupakan aplikasi Android berbasis Kotlin yang menerapkan Retrofit sebagai HTTP Client untuk menghubungkan aplikasi dengan REST API. Aplikasi digunakan untuk melakukan proses login menggunakan API, menyimpan token autentikasi, serta menampilkan dan mengelola data pasien menggunakan RecyclerView. Data pasien diambil dari endpoint API dengan mekanisme Authorization Bearer Token.

## ✨ Fitur Aplikasi
- Login API
- Menampilkan data pasien
- Tambah data pasien
- Edit data pasien
- Hapus data pasien
- Logout
- Loading dan handling error
- Authentication menggunakan Bearer Token

## Endpoint API

| Fitur | Method | Endpoint |
|---|---|---|
| Login | POST | `https://api.pahrul.my.id/api/login` |
| Data Pasien | GET | `https://api.pahrul.my.id/api/pasien` |
| Tambah Pasien | POST | `https://api.pahrul.my.id/api/pasien` |
| Edit Pasien | PUT | `https://api.pahrul.my.id/api/pasien/{id}` |
| Hapus Pasien | DELETE | `https://api.pahrul.my.id/api/pasien/{id}` |

## 🖼️ Screenshot Aplikasi
### Halaman Login
<p align="center">
  <img src="screenshots/halaman login.jpeg" width="45%" />
</p>

### Halaman Data Pasien
<p align="center">
  <img src="screenshots/halaman data pasien.jpeg" width="45%" />
</p>

### Tambah Data Pasien
<p align="center">
  <img src="screenshots/tambah data pasien.jpeg" width="45%" />
  <img src="screenshots/setelah tambah data pasien.jpeg" width="45%" />
</p>

### Edit Data Pasien
<p align="center">
  <img src="screenshots/edit data pasien.jpeg" width="45%" />
  <img src="screenshots/setelah edit data pasien.jpeg" width="45%" />
</p>

### Hapus Data Pasien
<p align="center">
  <img src="screenshots/hapus data pasien .jpeg" width="45%" />
  <img src="screenshots/setelah hapus data pasien.jpeg" width="45%" />
</p>

### Logout Dialog
<p align="center">
  <img src="screenshots/dialog logout.jpeg" width="45%" />
</p>
