# Katalon Automation – automationexercise.com (Tugas Tema 3 & 4)

Aplikasi yang diuji: https://www.automationexercise.com (simulasi toko online).
Fitur yang dites: **Register Account, Login, View Product, Add to Cart, View Cart, Checkout**.

## 1. Cara membuka & menjalankan

1. Katalon Studio → **File > Open Project** → pilih folder `AutomationExercise_Katalon`.
2. Jalankan `Test Suites/Collection/TSC_Regression_Run` (TSC utama tugas: Chrome + profile Staging, Chrome (headless) + profile Dev).
   Semua suite hanya memakai Chrome. Di `TSC_Regression_Run` Chrome dijalankan 2 kali (biasa dan headless) supaya tetap memenuhi syarat minimal 2 browser.
3. Akun test **Tester IFR / tester0112@yopmail.com** otomatis didaftarkan oleh `Ensure_Test_Account` kalau belum ada. Test case yang butuh akun ini (TC002, TC003, TC004 skenario WRONG_PASSWORD, TC009) memanggil `Ensure_Test_Account` sendiri di langkah pertama, jadi aman dijalankan satu per satu maupun lewat suite mana pun.

### Catatan: iklan di automationexercise.com
Web ini memasang iklan full-screen Google (URL berakhiran `#google_vignette`) yang muncul saat link diklik, sehingga halaman tujuan tidak terbuka.
Karena itu, link navigasi (Continue, Logout, Delete Account, View Product, Proceed To Checkout, Place Order) dibuka lewat `navigateToUrl`, dan keyword `removeAds` menghapus elemen iklan sebelum ada klik tombol.

### Catatan: warning di log yang aman diabaikan
- `Unable to find CDP implementation matching ...` muncul karena versi Chrome lebih baru dari versi Selenium bawaan Katalon. Ini hanya warning untuk fitur DevTools, test tetap jalan normal.
- `WARN ... not found` dari keyword `waitForElement...` dengan FailureHandling OPTIONAL hanya catatan pengecekan elemen opsional, bukan error. Yang dihitung gagal hanya baris `FAILED` / `ERROR`.

## 2. Aturan variabel

| Jenis | Isi | Lokasi |
|------|-----|--------|
| **Global Variable (Profiles)** | Hanya konfigurasi, bukan data test: `baseUrl`, `environment`, `timeout`, `shortTimeout`, `screenshotFolder`, `takeScreenshot` | `Profiles/default`, `Dev`, `Staging` |
| **Local Variable (tab Variables di test case)** | Semua data test: akun, alamat, produk, quantity, data kartu, pesan error yang diharapkan | Masing-masing test case |
| **Variabel lokal di script** | Hasil hitungan sementara: email random, total harga, jumlah baris cart | Di dalam script (`String`, `int`) |
| **Data Files (DDT)** | Data yang di-loop | `loginInvalidData` (5 data), `productData` (3 data) |

Perbedaan antar profile:

| Variable | default | Dev | Staging |
|----------|---------|-----|---------|
| timeout | 10 | 20 | 10 |
| shortTimeout | 3 | 5 | 3 |
| screenshotFolder | Screenshots/default/ | Screenshots/Dev/ | Screenshots/Staging/ |
| takeScreenshot | true | true | false |

Kenapa ini cocok jadi Global Variable: nilainya bergantung pada environment/mesin yang menjalankan, bukan pada skenario. Contoh lain yang bisa ditambah: `headless`, `defaultBrowserSize`, atau `apiBaseUrl` kalau nanti ada tes API.

## 3. Struktur folder & penamaan (mengikuti materi Tema 4)

```
Profiles: default, Dev, Staging
Test Cases/Blocks
├── Negative Test Case
│   ├── TC002_Register_Existing_Email
│   ├── TC004_Login_Invalid_Credentials
│   ├── TC006_Search_Product_Not_Found
│   └── TC010_Checkout_Without_Login
├── Positive Test Case
│   ├── TC001_Register_New_Account
│   ├── TC003_Login_Valid_Credentials
│   ├── TC005_View_Product_Detail
│   ├── TC007_Add_To_Cart
│   ├── TC008_View_Cart_Remove_Product
│   └── TC009_Checkout_Place_Order
└── Reusable Test Case
    ├── Add_Product_To_Cart, Clear_Cart, Close_Browser, Ensure_Test_Account,
    └── Go_To_Login_Page, Login, Logout, Open_Browser, Register_Account
Object Repository: Page_Home, Page_Login, Page_Register, Page_Products,
                   Page_Product_Detail, Page_Cart, Page_Checkout, Page_Payment
Test Suites
├── Collection
│   ├── TSC_Regression_Run      <- TSC utama tugas
│   ├── TSC_DDT_Run
│   ├── TSC_E2E_Run
│   └── TSC_Smoke_Run
├── Data Driven Test
│   ├── Functional Login Testing/TS_DDT_Login_Invalid_Credentials     (loginInvalidData, 5 data)
│   ├── Functional Product Testing/TS_DDT_View_Product_MultiData      (productData, 3 data)
│   └── Functional Cart Testing/TS_DDT_Add_To_Cart_MultiData          (productData, 3 data)
└── Suite
    ├── End to End Testing/TS_E2E_User_Checkout_Flow
    ├── Functional Testing/TS_Functional_Register, _Login, _Product, _Cart, _Checkout
    ├── Regression Test/TS_Regression_Cart_Checkout, TS_Regression_Full_System
    └── Smoke Testing/TS_Smoke_Login, TS_Smoke_Product, TS_Smoke_Add_To_Cart
Data Files
├── Raw Data/loginInvalidData.xlsx, productData.xlsx
└── Test Data/loginInvalidData, productData
Keywords: com.automationexercise.Utilities (randomEmail, parsePrice, removeAds, screenshot)
Test Listeners: Screenshot_On_Failure (screenshot otomatis kalau test gagal)
```

Isi Test Suite Collection:

| TSC | Test Suite | Browser & Profile |
|-----|-----------|-------------------|
| TSC_Regression_Run | TS_Functional_Register, 3 suite TS_DDT_*, TS_E2E_User_Checkout_Flow | Chrome (Staging) + Chrome headless (Dev) |
| TSC_DDT_Run | 3 suite TS_DDT_* | Chrome (default) |
| TSC_E2E_Run | TS_E2E_User_Checkout_Flow | Chrome (default) |
| TSC_Smoke_Run | 3 suite TS_Smoke_* | Chrome (default) |

## 4. Pemetaan ke ketentuan tugas

| No | Ketentuan | Implementasi |
|----|-----------|--------------|
| 1 | Min. 1 Test Suite Collection | 4 TSC di folder `Collection`, utamanya `TSC_Regression_Run` |
| 2 | Min. 2 Test Suite, salah satunya DDT (min. 3 data) | `TSC_Regression_Run` berisi 5 suite, 3 di antaranya DDT (5 data login, 3 data produk) |
| 3 | Penamaan rapi | Mengikuti materi: `TC001_`, `TS_DDT_`, `TS_E2E_`, `TS_Functional_`, `TS_Regression_`, `TS_Smoke_`, `TSC_..._Run`, data file camelCase di Raw Data / Test Data |
| 4 | Execution profile + min. 2 browser | 3 profile; `TSC_Regression_Run` jalan di Chrome dan Chrome (headless) |
| 5 | If Else & Switch Case | If Else: `Open_Browser`, `Ensure_Test_Account`, `Clear_Cart`, `TC003`, `TC002`, `TC006`. Switch Case: `Register_Account` (title), `TC004` (skenario) |
| 6 | Variabel & profil | Lihat poin 2 |
| 7 | Video | Dikerjakan sendiri (poin 6) |
| 8 | Submit GitHub | Poin 7 |

## 5. Skenario

| ID | Fitur | Tipe | Skenario | Expected |
|----|-------|------|----------|----------|
| TC001 | Register | Positif | Register akun baru (email random) lalu hapus akun | *Account Created!*, *Logged in as Tester Baru*, *Account Deleted!* |
| TC002 | Register | Negatif | Signup dengan email yang sudah terdaftar | *Email Address already exist!* |
| TC003 | Login | Positif | Login dengan akun Tester IFR | *Logged in as Tester IFR*, logout berhasil |
| TC004 | Login | Negatif (DDT) | Password salah, email belum terdaftar, email kosong, password kosong, format email salah | Pesan error atau validasi browser, user tidak login |
| TC005 | View Product | Positif (DDT) | Buka All Products → View Product (Blue Top, Men Tshirt, Sleeveless Dress) | Nama, harga, kategori sesuai |
| TC006 | View Product | Negatif | Cari produk yang tidak ada | Hasil pencarian 0 |
| TC007 | Add to Cart | Positif (DDT) | Tambah produk dengan quantity 1/2/3 | Nama, harga, quantity, total (harga × qty) benar di cart |
| TC008 | View Cart | Positif | Tambah 2 produk, hapus 1 | Cart berisi 2 produk lalu tersisa 1 |
| TC009 | Checkout | Positif (E2E) | Login → kosongkan cart → tambah produk → checkout → bayar | Alamat & produk benar, *Order Placed!* |
| TC010 | Checkout | Negatif | Checkout tanpa login | Muncul pesan *Register / Login account to proceed on checkout* |

Kalau test case DDT dijalankan di suite biasa (Functional / Regression / Smoke), test case itu memakai nilai default dari tab Variables-nya.
Data kartu di TC009 adalah kartu dummy (4111 1111 1111 1111). Web ini hanya simulasi, tidak ada pembayaran sungguhan.

## 6. Ide alur video

1. Tunjukkan web dan 6 fitur yang dites.
2. Jelaskan struktur project, Profiles (config saja), dan variabel lokal di tab Variables test case.
3. Tunjukkan If Else dan Switch Case di Script mode.
4. Tunjukkan Data Files Excel dan Data Binding di suite `TS_DDT_*`.
5. Jalankan `Collection/TSC_Regression_Run`.
6. Buka Reports dan jelaskan hasil pass/fail.

## 7. Upload ke GitHub

```bash
cd AutomationExercise_Katalon
git init
git add .
git commit -m "Katalon automation Tema 3 & 4 - automationexercise.com"
git branch -M main
git remote add origin https://github.com/<username>/<nama-repo>.git
git push -u origin main
```
