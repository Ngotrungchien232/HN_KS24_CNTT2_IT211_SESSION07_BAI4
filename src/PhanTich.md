# PHẦN 1 - Bảng phân tích

| Tiêu chí | @RestControllerAdvice | @AfterThrowing |
|---|---|---|
| Phạm vi hoạt động | Chỉ xử lý lỗi từ tầng Controller | Hoạt động ở nhiều tầng như Service, Repository |
| Can thiệp JSON trả về | Có thể chỉnh status code, response body | Không chỉnh được response |
| Ghi log | Có thể ghi log | Chuyên dùng để ghi log, audit |
| Ngăn exception | Có thể bắt và xử lý lỗi | Chỉ quan sát exception |
| Độ phức tạp | Trung bình | Đơn giản |
| Phù hợp với | Trả JSON lỗi cho client | Ghi log nội bộ hệ thống |

---

# PHẦN 2 - Lựa chọn công cụ

## Yêu cầu 1: Trả JSON lỗi chuẩn cho client

Dùng `@RestControllerAdvice`

Lý do:
- Làm việc ở tầng Web
- Có thể xử lý HTTP status
- Tùy chỉnh JSON response dễ dàng

---

## Yêu cầu 2: Ghi log chi tiết để debug

Dùng `@AfterThrowing`

Lý do:
- Hoạt động ở tầng Service
- Ghi log trước khi exception đi lên Controller
- Phù hợp để monitor và audit hệ thống