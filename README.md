# Matematika FST UNJA — QA & Katalon

Repo kerja untuk pengujian situs **Prodi Matematika FST UNJA** (Kelompok 1). Manual test case sudah selesai; automation Katalon dikerjakan berikutnya.

- Objek: https://matematikafst.unja.ac.id/
- Deadline: **15 Desember 2026, 08.00 WIB**
- Pemilik repo: Hanan Rizqullah (`hanansj789`)

## Status singkat

| Bagian | Target | Selesai | Hasil |
|---|---:|---:|---|
| Manual test case | 20 | 20 | 18 Pass, 2 Fail |
| Katalon automation | 8 | 0 | Belum jalan |

Detail per TC ada di [`STATUS.md`](STATUS.md).

## Link

- **Manual test case (Google Sheets, Viewer):** https://docs.google.com/spreadsheets/d/1KB7wQMIme9ZQeRsLxm-06-BZvNmbW68pL7lp4gR5nQ0/edit?usp=sharing
- **Folder Drive:** https://drive.google.com/drive/folders/1pZTvz8W5aiukxWi_NOr-NwKfdK8JrFCU
- **Evidence:** https://drive.google.com/drive/folders/1qpRWXCJ5vlprBbfqD2NV-27hcK3lVRN-
- **Handoff Katalon (DOCX):** https://drive.google.com/file/d/1cW7MuZSD8FU_maDFrPchSSuU1GvUjQop/view

## Isi repo

```
.
├── AGENTS.md                  # aturan untuk AI agent / kontributor
├── STATUS.md                  # progress manual + Katalon
├── README.md
├── docs/
│   ├── manual-test-cases.md   # snapshot 20 TC
│   ├── findings.md            # 2 temuan navigasi
│   └── katalon-handoff.md     # setup & acceptance criteria
├── katalon/
│   ├── README.md
│   ├── scripts/               # 8 script Groovy siap tempel
│   └── results/               # report, screenshot, zip
└── .gitignore
```

## Cara pakai

1. Baca [`AGENTS.md`](AGENTS.md) sebelum mengubah apa pun.
2. Cek [`STATUS.md`](STATUS.md) untuk progres terbaru.
3. Untuk Katalon, ikuti [`katalon/README.md`](katalon/README.md).
4. Setelah run, update `STATUS.md`, taruh report/screenshot di `katalon/results/`, lalu commit.

## Koordinasi

- Satu sumber kebenaran untuk TC manual tetap **Google Sheets** di atas.
- Repo ini adalah sumber kebenaran untuk **status automation, script, dan temuan**.
- Jangan mengubah expected outcome hanya supaya test Pass.
- Jangan commit kredensial, password, token, atau data pribadi.
- Untuk perubahan besar, buat branch lalu Pull Request; jangan force-push ke `main`.
- Tracking automation: [Issue #1](https://github.com/hanansj789/matematika-fst-qa/issues/1). Komentar di sana setelah run selesai.

## Anggota

- Hanan Rizqullah — beranda & navigasi
- Muhammad Fazha Nararya Nugraha — profil & akademik
- Fharel Sapvela Dwipa — berita, pengumuman, agenda, pencarian
- Mahesa Kanaka Raya — pencarian lanjutan, form, 404
