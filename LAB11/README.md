# LAB 11 – Mã hóa đối xứng hiện đại

> Trên Classroom đây là bài **LAB 11** (tài liệu hướng dẫn `LAB2_HuongDan.pdf`).

- Họ và tên: Lâm Thái Hòa
- MSSV: 1150080053
- Lớp: CNPM1

## Nội dung
- 2.1 DES, 2.2 TripleDES, 2.3 AES-GCM + Register/Login (SQL Server), 2.4 RC4, 2.5 Twofish (BouncyCastle)
- 2.6 Nâng cao 01: AES-256-CTR (Java), Nâng cao 02: AES-256-CBC (Python Tkinter)
- Menu chính `frm_Menu`, kết nối SQL Server `frm_KetNoiSQL`, lịch sử `frm_LichSu`

## Cấu trúc
```
pom.xml                      Maven, package week_02, main class week_02.frm_Menu
src/main/java/week_02/       20 lớp Java (Cipher + form Swing)
sql/                         00_Bat_TCP_14333_MixedMode.ps1, 01_Tao_CSDL.sql, 02_Tao_Tai_Khoan_SQL.sql, 03_Kiem_Tra_Du_Lieu.sql
python/aes_cbc_gui.py        Bài nâng cao 02 (AES-CBC)
screenshots/                 Ảnh kết quả chạy trên máy
LAB11_CNPM1_1150080053_Lâm Thái Hòa.docx   Báo cáo
```

## Cách chạy
Yêu cầu: JDK 17+ (đã chạy với JDK 21), Maven, Python 3.10+.

```
mvn clean package -DskipTests
mvn exec:java                          # hoặc chạy week_02.frm_Menu trong IDE
```

Python:
```
py -m pip install cryptography
cd python
py aes_cbc_gui.py --self-test
py aes_cbc_gui.py
```

SQL Server (cho bài 2.3 và lịch sử): bật TCP/IP cổng 14333 + Mixed Mode
(`sql/00_Bat_TCP_14333_MixedMode.ps1`, chạy bằng quyền Administrator), rồi chạy `01_Tao_CSDL.sql`,
`02_Tao_Tai_Khoan_SQL.sql` (thay `DOI_MAT_KHAU_TRUOC_KHI_CHAY` bằng mật khẩu của bạn). Trên form Kết nối SQL Server nhập mật khẩu của `lab2_user`.

## Kết quả
- RC4: `Plaintext` / `Key` → `BBF316E8D940AF0AD3`
- DES/3DES/Twofish/AES-CTR: giải mã đúng, báo lỗi khi sai khóa/IV
- Python self-test: `SELF-TEST OK`
- Phần SQL Server (2.3 Register/Login, lịch sử) chưa thực hiện trên máy.
