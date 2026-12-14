# AGENTS.md — Source of Truth

Dokumen ini untuk AI agent dan kontributor yang bekerja di repo ini. Baca sampai selesai sebelum mengubah file atau menjalankan automation.

## 1. Tujuan

Menyelesaikan pengujian situs **Prodi Matematika FST UNJA**:

- 20 manual test case: **sudah dieksekusi** (18 Pass, 2 Fail).
- 8 automation Katalon: **belum**, menjadi pekerjaan berikutnya.
- Objek: https://matematikafst.unja.ac.id/
- Deadline: 15 Desember 2026, 08.00 WIB.

## 2. Urutan sumber kebenaran

Kalau ada konflik, pakai urutan ini:

1. **Google Sheets manual test case** — 20 TC, langkah, actual result, evidence.
   https://docs.google.com/spreadsheets/d/1KB7wQMIme9ZQeRsLxm-06-BZvNmbW68pL7lp4gR5nQ0/edit?usp=sharing
2. **`STATUS.md`** — progres terbaru manual dan Katalon.
3. **`docs/findings.md`** — temuan yang sudah dikonfirmasi.
4. **`katalon/scripts/*.groovy`** — script automation yang dipakai.
5. **`docs/manual-test-cases.md`** — snapshot TC; bukan pengganti sheet.

Jangan mengarang hasil. Kalau belum dijalankan, tulis `Not Run`.

## 3. Scope

Yang boleh diuji:

- Halaman publik: beranda, profil, akademik, riset, kemahasiswaan, berita, pengumuman, agenda, kontak, 404.
- Pencarian global.
- Validasi form kontak (tanpa submit terkirim).

Non-goals:

- Login, forum, atau area admin.
- Mengirim pesan kontak, mengubah data, atau melakukan transaksi.
- Menguji situs prodi lain.
- Automation mobile/API.

## 4. Aturan wajib

1. **Jangan submit form kontak sampai terkirim.** Klik Submit hanya untuk memicu validasi.
2. **Jangan login** atau memakai kredensial siapa pun.
3. **Jangan mengubah expected outcome** agar test Pass. Kalau gagal, catat Fail + bukti.
4. **Jangan memakai Record Web.** Pakai script di `katalon/scripts/`.
5. Chrome, viewport **1366x900**.
6. Setiap test case harus independen: buka browser, jalankan, ambil screenshot, tutup browser.
7. Selector berbasis teks/atribut; jangan index `(//button)[3]`.
8. Screenshot wajib per TC: `TC-*.png`.
9. Data situs bisa berubah. Kalau assert angka gagal karena konten berubah, laporkan dulu; jangan diam-diam melonggarkan assert.
10. Jangan commit kredensial, token, password, atau data pribadi.

## 5. Lingkungan

- Katalon Studio 9 atau 10.
- Chrome stabil.
- RAM minimal 8 GB, disk minimal 2 GB kosong.
- Akun Katalon: login manual oleh manusia. Agent tidak boleh meminta password.

Kalau Katalon belum terpasang, **berhenti dan tanya manusia**. Jangan install sendiri.

## 6. Cara menjalankan Katalon

1. Buat Web project `MATH-UNJA-Katalon`.
2. Buat 8 test case dengan nama sesuai daftar di `STATUS.md`.
3. Tempel isi `katalon/scripts/<TC>.groovy`.
4. Buat Test Suite `TS-Math-TE`.
5. Jalankan di Chrome.
6. Export HTML report, kumpulkan 8 screenshot, zip project.
7. Update `STATUS.md` dan taruh artefak di `katalon/results/`.

Detail: [`katalon/README.md`](katalon/README.md) dan [`docs/katalon-handoff.md`](docs/katalon-handoff.md).

## 7. Definition of done (Katalon)

- 8 test case ada dan bisa dijalankan ulang dari suite.
- HTML report tersedia.
- 8 screenshot ada.
- Tabel Pass/Fail di `STATUS.md` terisi.
- Kegagalan dijelaskan: langkah, actual, screenshot, dugaan penyebab.
- Zip project + report ada di `katalon/results/`.
- Tidak ada kredensial atau data pribadi di repo.

## 8. Cara update progress

```bash
git pull
# edit STATUS.md / docs / scripts
git add .
git commit -m "katalon: run TC-HOME-01..TC-ERROR-01"
git push origin main
```

Untuk perubahan besar: buat branch `katalon/<nama>` lalu Pull Request. Jangan force-push ke `main`.

## 9. Temuan yang sudah dikonfirmasi

- **F-01** — Tombol “Semua Berita” di beranda mengarah ke situs Prodi Sistem Informasi (`si.fst.unja.ac.id`), bukan berita Matematika.
- **F-02** — Menu **BERITA** membuka `/index.php/berita-prodi/` yang kosong (hanya header/footer).

Detail dan bukti: [`docs/findings.md`](docs/findings.md).

## 10. Link

- Manual sheet: https://docs.google.com/spreadsheets/d/1KB7wQMIme9ZQeRsLxm-06-BZvNmbW68pL7lp4gR5nQ0/edit?usp=sharing
- Drive: https://drive.google.com/drive/folders/1pZTvz8W5aiukxWi_NOr-NwKfdK8JrFCU
- Evidence: https://drive.google.com/drive/folders/1qpRWXCJ5vlprBbfqD2NV-27hcK3lVRN-
- Handoff DOCX: https://drive.google.com/file/d/1cW7MuZSD8FU_maDFrPchSSuU1GvUjQop/view
