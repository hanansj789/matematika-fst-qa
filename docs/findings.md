# Findings

Temuan yang sudah dikonfirmasi lewat eksekusi manual pada 14 Desember 2026.

---

## F-01 — Tombol “Semua Berita” mengarah ke situs Prodi Sistem Informasi

- **TC:** TC-NAV-02
- **Halaman:** beranda → tombol “Semua Berita”
- **Expected:** membuka arsip berita Prodi Matematika.
- **Actual:** membuka `https://si.fst.unja.ac.id/index.php/category/berita/`, halaman “Category: Berita” milik Prodi Sistem Informasi.
- **Dampak:** pengunjung keluar dari situs Matematika dan melihat berita prodi lain.
- **Evidence:** `TC-NAV-02.png`
- **Status:** Fail

---

## F-02 — Menu BERITA membuka halaman kosong

- **TC:** TC-NAV-03
- **Halaman:** menu **BERITA**
- **Expected:** menampilkan daftar berita Prodi Matematika.
- **Actual:** membuka `/index.php/berita-prodi/`; hanya header dan footer, tanpa judul maupun daftar berita.
- **Catatan:** konten berita sebenarnya ada di `/index.php/akreditasi-sertifikasi-2/` (“Berita Prodi”).
- **Dampak:** pengunjung tidak menemukan berita dari menu utama.
- **Evidence:** `TC-NAV-03.png`
- **Status:** Fail

---

## Template temuan baru

```md
## F-XX — <judul singkat>

- **TC:** TC-...
- **Halaman:** ...
- **Expected:** ...
- **Actual:** ...
- **Dampak:** ...
- **Evidence:** TC-....png
- **Status:** Fail / Blocked
```

Jangan mengubah expected outcome hanya agar temuan terlihat Pass.
