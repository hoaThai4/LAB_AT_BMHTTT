# LAB 9 – Remote DNS Cache Poisoning (Kaminsky) trong môi trường pfSense cô lập

- Họ và tên: Lâm Thái Hòa
- Mã số sinh viên: 1150080053
- Lớp: CNPM1

> Trên Classroom đây là bài **LAB 9**. Tài liệu của giảng viên đặt tên là "LAB 10"
> (`LAB10.zip`), nên các file tài nguyên và mẫu báo cáo trong thư mục này vẫn giữ tên `LAB10_*`.

## Nội dung thư mục
- `LAB9_CNPM1_1150080053_Lâm Thái Hòa.docx`: báo cáo
- `LAB10_Resources/`: script và cấu hình được cung cấp (DNS server, attacker, auth DNS relay, pfSense, Wireshark)
- `LAB10_MauBaoCao.docx`: mẫu báo cáo

## Nội dung đã thực hiện
- Tách máy ATTACKER (Kali) sang mạng ATTACKNET phía sau pfSense, không sniff được lưu lượng DNS-SERVER.
- Dựng baseline BIND9 trên DNS-SERVER, AUTH-DNS/RELAY trên APP-TEST, kiểm tra từ VICTIM.
- Task 1: Remote cache poisoning / mô phỏng Kaminsky bằng resolver mô phỏng và domain `.test`.
- Task 2: So sánh cache trước/sau, phân tích bản ghi NS và glue (Additional).
- Khôi phục BIND9 và hardening: recursion ACL, source-port randomization, DNSSEC.
- Trả lời các câu hỏi phân tích.
