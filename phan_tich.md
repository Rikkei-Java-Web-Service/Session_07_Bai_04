# Phân tích Bài 4

## Bảng so sánh @RestControllerAdvice vs @AfterThrowing

| Tiêu chí | @RestControllerAdvice | @AfterThrowing (AOP) |
|---|---|---|
| **Phạm vi hoạt động** | Chỉ tầng Web (Controller layer) | Bất kỳ tầng nào (Service, Repository...) |
| **Kiểm soát HTTP Response** | Hoàn toàn: đặt HTTP status, cấu trúc JSON tùy ý | Không thể — không biết gì về HTTP |
| **Ghi Log ngầm** | Không phải mục đích chính | Đây chính xác là mục đích của nó |
| **Thay đổi cấu trúc phản hồi** | Dễ dàng: trả về DTO tùy ý | Không thể — chỉ quan sát, không can thiệp |
| **Tích hợp Spring MVC** | Tích hợp sâu với DispatcherServlet | Độc lập, không phụ thuộc Spring MVC |
| **Che giấu StackTrace** | Có — trả về JSON không lộ stack | Không — cần kết hợp với handler khác |

## Lựa chọn tối ưu

- **@RestControllerAdvice** → Dùng để xây dựng **HTTP Error Response** (JSON chuẩn trả về client).
- **@AfterThrowing** → Dùng để **Audit Log** (ghi log nội bộ bí mật khi có exception ở tầng Service).

## Kết hợp tốt nhất

Dùng **cả hai** đồng thời:
1. `@AfterThrowing` ở tầng Service: bắt exception → ghi log chi tiết (nội bộ) → exception tiếp tục lan lên.
2. `@RestControllerAdvice` ở tầng Web: nhận exception → trả về JSON `{"status": 404, "message": "..."}` sạch cho client.
