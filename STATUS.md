# STATUS — Progress

Terakhir diperbarui: **14 Desember 2026**

## Manual test case

| Anggota | Jumlah | Pass | Fail | Status |
|---|---:|---:|---:|---|
| Hanan Rizqullah | 5 | 3 | 2 | Selesai |
| Muhammad Fazha Nararya Nugraha | 5 | 5 | 0 | Selesai |
| Fharel Sapvela Dwipa | 5 | 5 | 0 | Selesai |
| Mahesa Kanaka Raya | 5 | 5 | 0 | Selesai |
| **Total** | **20** | **18** | **2** | **Selesai** |

Semua 20 evidence ada di folder Drive, dan sudah di-hyperlink di sheet manual.

## Katalon automation

| TC | Script | Expected utama | Status | Evidence | Catatan |
|---|---|---|---|---|---|
| TC-HOME-01 | `scripts/TC-HOME-01.groovy` | Teks “Kenapa Harus Kuliah di Matematika” dan “Akreditasi Baik” | Not Run | — | — |
| TC-NAV-01 | `scripts/TC-NAV-01.groovy` | Hover PROFIL → Sejarah, URL `/sejarah/` | Not Run | — | — |
| TC-DOSEN-01 | `scripts/TC-DOSEN-01.groovy` | Nama “SYAMSYIDA ROZI” dan “SARMADA” tampil | Not Run | — | — |
| TC-BERITA-01 | `scripts/TC-BERITA-01.groovy` | “Berita Prodi” + minimal 10 tautan Baca Selengkapnya | Not Run | — | — |
| TC-SEARCH-01 | `scripts/TC-SEARCH-01.groovy` | “Search Results for: matematika” + “Matematika Terapan” | Not Run | — | — |
| TC-SEARCH-02 | `scripts/TC-SEARCH-02.groovy` | “Nothing Found” | Not Run | — | — |
| TC-CONTACT-01 | `scripts/TC-CONTACT-01.groovy` | Minimal 3 error `.wpforms-error` setelah Submit kosong | Not Run | — | Jangan isi form sampai terkirim |
| TC-ERROR-01 | `scripts/TC-ERROR-01.groovy` | “Oops! That page can” + “Maybe try one of the links below” | Not Run | — | — |

**Ringkasan Katalon:** 0 / 8 selesai.

## Blockers

- Katalon Studio belum tentu terpasang di laptop eksekutor.
- Login/aktivasi Katalon harus dilakukan manusia.
- Folder Drive saat ini **Viewer**; hasil zip dikirim ke ketua, bukan diupload langsung.

## Next actions

1. Siapkan project `MATH-UNJA-Katalon` di laptop yang ada Katalon.
2. Tempel 8 script dari `katalon/scripts/`.
3. Jalankan suite di Chrome 1366x900.
4. Export report, kumpulkan 8 screenshot, zip.
5. Update tabel di atas + taruh artefak di `katalon/results/`.
6. Commit dan push.

## Riwayat

- **14 Des 2026** — Manual 20 TC selesai; 18 Pass, 2 Fail. Repo dibuat.
