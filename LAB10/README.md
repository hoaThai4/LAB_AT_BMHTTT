# LAB 10 – Mã hóa đối xứng cổ điển (Java Swing – Maven)

- Họ và tên: Lâm Thái Hòa
- Mã số sinh viên: 1150080053
- Lớp: CNPM1

> Trên Classroom đây là bài **LAB 10** (tài liệu hướng dẫn `LAB1_HuongDan.pdf`).

## Nội dung
- Bài 1.1 – 1.6: Caesar, Vigenère, Rail Fence, Playfair, Transposition (hoán vị cột), Autokey
- Nâng cao 01: form tổng hợp 6 thuật toán, lưu lịch sử vào cơ sở dữ liệu (`frm_TongHop`, `HistoryDao`)
- Nâng cao 02: tấn công mật mã cổ điển (vét cạn, phân tích tần suất) (`frm_TanCong`, `AttackDemos`)
- Menu chính `frm_Menu`, kết nối CSDL `frm_KetNoiSQL`, xem lịch sử `frm_LichSu`

## Cấu trúc
```
pom.xml                    Maven, main class week_01.frm_Menu
src/main/java/week_01/     Lớp thuật toán + form Swing
sql/01_setup_postgres.sql  Tạo tài khoản, CSDL và bảng lịch sử
output/                    File bản mã mẫu
LAB10_CNPM1_1150080053_Lâm Thái Hòa.docx   Báo cáo
```

## Cách chạy
Yêu cầu: JDK 17+, Maven, PostgreSQL.

```
mvn clean package -DskipTests
mvn exec:java
```

CSDL: mở `sql/01_setup_postgres.sql`, thay `DOI_MAT_KHAU_TRUOC_KHI_CHAY` bằng mật khẩu của bạn, rồi chạy
`psql -h 127.0.0.1 -U postgres -f sql/01_setup_postgres.sql`. Trên form Kết nối nhập đúng mật khẩu đó.

## Ghi chú
Đề dùng SQL Server; bài này dùng PostgreSQL 17 (chỉ khác chuỗi kết nối trong `DbConfig`).
