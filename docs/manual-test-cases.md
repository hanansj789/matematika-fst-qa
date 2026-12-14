# Manual Test Cases — Snapshot

Sumber utama tetap Google Sheets:
https://docs.google.com/spreadsheets/d/1KB7wQMIme9ZQeRsLxm-06-BZvNmbW68pL7lp4gR5nQ0/edit?usp=sharing

Snapshot ini untuk konteks repo. Kalau berbeda, ikuti sheet.

| TC_ID | PIC | Modul | Skenario | Status | Evidence |
|---|---|---|---|---|---|
| TC-HOME-01 | Hanan | Beranda | Beranda memuat sambutan dan section utama | Pass | TC-HOME-01.png |
| TC-NAV-01 | Hanan | Navigasi | Dropdown PROFIL → Sejarah | Pass | TC-NAV-01.png |
| TC-NAV-02 | Hanan | Navigasi | Tombol Semua Berita di beranda | Fail | TC-NAV-02.png |
| TC-NAV-03 | Hanan | Navigasi | Menu BERITA | Fail | TC-NAV-03.png |
| TC-HOME-02 | Hanan | Beranda | Video profil di beranda | Pass | TC-HOME-02.png |
| TC-DOSEN-01 | Fazha | Profil | Daftar tenaga pendidik | Pass | TC-DOSEN-01.png |
| TC-SEJARAH-01 | Fazha | Profil | Halaman Sejarah | Pass | TC-SEJARAH-01.png |
| TC-AKREDITASI-01 | Fazha | Profil | Halaman Akreditasi & Sertifikasi | Pass | TC-AKREDITASI-01.png |
| TC-KURIKULUM-01 | Fazha | Akademik | Halaman Kurikulum & Silabus | Pass | TC-KURIKULUM-01.png |
| TC-KALENDER-01 | Fazha | Akademik | Halaman Kalender Akademik | Pass | TC-KALENDER-01.png |
| TC-BERITA-01 | Fharel | Berita | Daftar Berita Prodi | Pass | TC-BERITA-01.png |
| TC-BERITA-02 | Fharel | Berita | Detail berita | Pass | TC-BERITA-02.png |
| TC-PENGUMUMAN-01 | Fharel | Pengumuman | Halaman Pengumuman | Pass | TC-PENGUMUMAN-01.png |
| TC-AGENDA-01 | Fharel | Agenda | Halaman Agenda Kegiatan | Pass | TC-AGENDA-01.png |
| TC-SEARCH-01 | Fharel | Pencarian | Pencarian kata kunci valid | Pass | TC-SEARCH-01.png |
| TC-SEARCH-02 | Mahesa | Pencarian | Pencarian tanpa hasil | Pass | TC-SEARCH-02.png |
| TC-SEARCH-03 | Mahesa | Pencarian | Pencarian hanya spasi | Pass | TC-SEARCH-03.png |
| TC-CONTACT-01 | Mahesa | Form kontak | Field wajib kosong | Pass | TC-CONTACT-01.png |
| TC-CONTACT-02 | Mahesa | Form kontak | Email tidak valid | Pass | TC-CONTACT-02.png |
| TC-ERROR-01 | Mahesa | Halaman error | URL tidak dikenal (404) | Pass | TC-ERROR-01.png |

**Total:** 20 TC — 18 Pass, 2 Fail.

## Requirement

| Req_ID | Requirement | Linked TC |
|---|---|---|
| FR-HOME-01 | Beranda memuat sambutan, keunggulan, berita, video | TC-HOME-01, TC-HOME-02 |
| FR-NAV-01 | Navigasi dan tautan beranda benar | TC-NAV-01, TC-NAV-02, TC-NAV-03 |
| FR-PROFIL-01 | Profil: sejarah, dosen, akreditasi | TC-DOSEN-01, TC-SEJARAH-01, TC-AKREDITASI-01 |
| FR-AKADEMIK-01 | Akademik: kurikulum, kalender | TC-KURIKULUM-01, TC-KALENDER-01 |
| FR-BERITA-01 | Berita prodi dan detail | TC-BERITA-01, TC-BERITA-02 |
| FR-INFO-01 | Pengumuman dan agenda | TC-PENGUMUMAN-01, TC-AGENDA-01 |
| FR-SEARCH-01 | Pencarian global dan empty state | TC-SEARCH-01, TC-SEARCH-02 |
| FR-SEARCH-02 | Input pencarian spasi/kosong | TC-SEARCH-03 |
| FR-CONTACT-01 | Validasi form kontak | TC-CONTACT-01, TC-CONTACT-02 |
| FR-ERROR-01 | Halaman 404 | TC-ERROR-01 |
