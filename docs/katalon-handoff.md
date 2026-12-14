# Katalon Handoff — Matematika FST UNJA

Dokumen lengkap (setup klik-per-klik + script):  
https://drive.google.com/file/d/1cW7MuZSD8FU_maDFrPchSSuU1GvUjQop/view

Repo ini menyimpan versi teks script di `katalon/scripts/` supaya bisa di-review lewat Git.

## Target

- 8 test case, semua halaman publik.
- Chrome, viewport **1366x900**.
- Tanpa login, tanpa submit form terkirim, tanpa mengubah data.

## Mapping

| TC | Halaman | Assert utama |
|---|---|---|
| TC-HOME-01 | `/` | “Kenapa Harus Kuliah di Matematika”, “Akreditasi Baik” |
| TC-NAV-01 | `/` | Hover PROFIL, klik Sejarah, URL `/sejarah/` |
| TC-DOSEN-01 | `/index.php/tenaga-pendidik-dosen/` | “SYAMSYIDA ROZI”, “SARMADA” |
| TC-BERITA-01 | `/index.php/akreditasi-sertifikasi-2/` | “Berita Prodi”, ≥10 tautan “Baca Selengkapnya” |
| TC-SEARCH-01 | `/?s=matematika` | “Search Results for: matematika”, “Matematika Terapan” |
| TC-SEARCH-02 | `/?s=zzzzqqqq` | “Nothing Found” |
| TC-CONTACT-01 | `/index.php/form-kontak/` | ≥3 `.wpforms-error` setelah Submit kosong |
| TC-ERROR-01 | `/halaman-tidak-ada-xyz/` | “Oops! That page can”, “Maybe try one of the links below” |

## Acceptance criteria

- Project bisa dibuka dan suite dijalankan ulang.
- HTML report tersedia.
- 8 screenshot `TC-*.png` tersedia.
- `STATUS.md` diperbarui dengan Pass/Fail dan catatan.
- Zip project + report ada di `katalon/results/`.

## Aturan

- Jangan memakai Record Web.
- Jangan submit form kontak sampai terkirim.
- Jangan login.
- Kalau selector gagal, perbaiki selector; jangan mengubah expected.
- Kalau data situs berubah (jumlah hasil/berita), laporkan dulu.
