# Katalon — Cara Menjalankan

## Prasyarat

- Katalon Studio 9 atau 10 (login manual oleh manusia).
- Chrome stabil.
- RAM minimal 8 GB, disk kosong minimal 2 GB.
- Internet untuk situs objek dan WebDriver.

Kalau Katalon belum terpasang, berhenti dan tanya pemilik laptop. Jangan install otomatis.

## Setup

1. Buka Katalon Studio → **File > New > Project**.
2. Nama: `MATH-UNJA-Katalon`, tipe **Web**.
3. **Project > Settings > Execution**: Default browser **Chrome**, default wait **10 detik**.
4. Buat 8 Test Case:
   `TC-HOME-01`, `TC-NAV-01`, `TC-DOSEN-01`, `TC-BERITA-01`, `TC-SEARCH-01`, `TC-SEARCH-02`, `TC-CONTACT-01`, `TC-ERROR-01`.
5. Tempel isi file `katalon/scripts/<TC>.groovy` ke test case yang sesuai.
6. Buat Test Suite `TS-Math-TE`, tambahkan 8 test case.
7. Jalankan di Chrome.

## Struktur script

Semua script memakai:

```groovy
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
```

Test Object dibuat runtime, jadi tidak perlu Object Repository manual.

## Setelah run

1. Buka `Reports/`, klik kanan report terbaru → **Open Report**.
2. Cari 8 file `TC-*.png` di folder project.
3. Zip project + report → taruh di `katalon/results/`.
4. Update `STATUS.md`: status per TC, evidence, catatan.
5. Commit dan push.

## Troubleshooting

- `ConditionType cannot be resolved` → tambahkan import.
- Element tidak ketemu → naikkan wait 20–30 detik, cek URL, cek halaman selesai load.
- Chrome tidak terbuka → cek Project Settings dan WebDriver.
- Assert jumlah link gagal → cek apakah data Berita Prodi berubah; jangan langsung menurunkan assert.
- Form error tidak terhitung → pastikan klik Submit setelah halaman selesai load.
