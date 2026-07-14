## 2. Mục tiêu bài làm
- Tái cấu trúc code theo SOLID để dễ mở rộng.
- Xử lý lỗi JWT đúng chuẩn HTTP 401.
- Đề xuất Tech Stack phù hợp cho hệ thống Rikkei Care.
- Phân tích thực thể và thiết kế ERD.

---

## 3. Phần 1: Refactoring

### 3.1. Vấn đề
`ClinicBillingService` đang xử lý quá nhiều việc: tính phí, áp dụng bảo hiểm, thanh toán và gửi thông báo. Điều này làm code khó bảo trì và khó mở rộng.

### 3.2. Giải pháp
Tách các phần có thể thay đổi thành các interface riêng:

- `InsurancePolicy`: xử lý chính sách bảo hiểm.
- `PaymentGateway`: xử lý phương thức thanh toán.
- `NotificationService`: gửi thông báo.
- `ClinicBillingService`: chỉ điều phối luồng nghiệp vụ.

Các thành phần được truyền vào bằng Dependency Injection. Nhờ đó, khi thêm bảo hiểm, cổng thanh toán hoặc kênh thông báo mới, không cần sửa logic chính.

### 3.3. Kết quả
Code đã chạy thành công với lệnh:

```bash
./gradlew test
```

Các trường hợp đã kiểm tra:

- Không có bảo hiểm.
- BHYT hỗ trợ 20%.
- Bảo Việt giảm phí cố định.
- Tổng tiền không âm.
- Thanh toán VNPay hoặc tiền mặt.
- Gửi thông báo SMS.
- Bệnh nhân bị khóa sẽ phát sinh ngoại lệ.

### 3.4. Lịch sử Prompt
**Prompt 1**

> Bạn là chuyên gia Java. Hãy phân tích `ClinicBillingService` và chỉ ra các vi phạm SOLID.

**Prompt 2**

> Hãy tái cấu trúc bằng Strategy Pattern. Tách `InsurancePolicy`, `PaymentGateway` và `NotificationService` thành các interface riêng, đồng thời sử dụng Dependency Injection.

---

## 4. Phần 2: Security

### 4.1. Nguyên nhân lỗi
Khi token sai định dạng hoặc hết hạn, JJWT phát sinh `MalformedJwtException` hoặc `ExpiredJwtException` trong `JwtAuthenticationFilter`.

Vì lỗi xảy ra trong Filter Chain, trước khi request đến Controller, nên `@ControllerAdvice` không xử lý được. Nếu không bắt lỗi tại filter, hệ thống có thể trả HTTP 500.

### 4.2. Giải pháp
Trong `JwtAuthenticationFilter`:

- Dùng `try-catch` để bắt `JwtException` và `IllegalArgumentException`.
- Chuyển lỗi sang `AuthenticationEntryPoint`.
- Trả response JSON thống nhất với HTTP 401.

Ví dụ:

```json
{
  "error": "INVALID_TOKEN",
  "message": "Token không hợp lệ hoặc đã hết hạn",
  "status": 401,
  "path": "/api/...",
  "timestamp": "2026-07-14T..."
}
```

### 4.3. Lịch sử Prompt
**Prompt 1**

> Vì sao `MalformedJwtException` trong filter lại gây lỗi 500? Hãy giải thích luồng Filter Chain và `ControllerAdvice`.

**Prompt 2**

> Hãy bắt `JwtException` trong filter và chuyển lỗi sang `AuthenticationEntryPoint` để trả JSON 401 thống nhất.

---

## 5. Phần 3: Phân tích hệ thống Rikkei Care

### 5.1. Tech Stack đề xuất

| Thành phần | Công nghệ |
|---|---|
| Backend | Java Spring Boot |
| Database | PostgreSQL |
| Frontend Web | ReactJS |
| Mobile | Flutter |
| Realtime | WebSocket |
| Cache/Event | Redis |

### 5.2. Nhận xét
- PostgreSQL phù hợp với dữ liệu lượt khám, hóa đơn và thanh toán vì hỗ trợ transaction và ràng buộc dữ liệu tốt.
- Nên bắt đầu bằng Modular Monolith, chưa cần dùng Microservices ngay.
- WebSocket cần heartbeat, reconnect và cơ chế đồng bộ lại trạng thái.
- Redis Pub/Sub không lưu sự kiện, nên PostgreSQL vẫn phải là nguồn dữ liệu chính.

### 5.3. Lịch sử Prompt
**Prompt 1**

> Hãy đề xuất Tech Stack cho hệ thống Rikkei Care có thanh toán, tính phí và theo dõi hàng đợi theo thời gian thực.

**Prompt 2**

> Hãy phản biện kiến trúc trên, đặc biệt là hạn chế của WebSocket và Redis Pub/Sub khi hệ thống mở rộng.

---

## 6. Phân tích thực thể

Các thực thể chính:

| Entity | Vai trò |
|---|---|
| `USER` | Lưu tài khoản người dùng |
| `ROLE`, `USER_ROLE` | Quản lý quyền |
| `PATIENT` | Lưu thông tin bệnh nhân |
| `DOCTOR` | Lưu thông tin bác sĩ |
| `CLINIC` | Lưu thông tin phòng khám |
| `SPECIALTY` | Lưu chuyên khoa |
| `DOCTOR_CLINIC` | Liên kết bác sĩ và phòng khám |
| `VISIT` | Lưu lượt khám |
| `QUEUE_TICKET` | Quản lý số thứ tự khám |
| `SERVICE` | Danh mục dịch vụ |
| `VISIT_SERVICE` | Dịch vụ sử dụng trong một lượt khám |
| `SURCHARGE_RULE` | Quy tắc phụ phí |
| `VISIT_SURCHARGE` | Phụ phí áp dụng cho lượt khám |
| `MEMBERSHIP_TIER` | Hạng thành viên |
| `PATIENT_MEMBERSHIP` | Thành viên của bệnh nhân |
| `INVOICE` | Hóa đơn |
| `PAYMENT` | Giao dịch thanh toán |

Một số ràng buộc quan trọng:

- Một bệnh nhân chỉ có tối đa một membership đang hoạt động.
- Giá dịch vụ và phụ phí được lưu snapshot để bảo vệ dữ liệu hóa đơn cũ.
- Số thứ tự khám không được trùng trong cùng phòng khám, chuyên khoa và ngày khám.

### Lịch sử Prompt
**Prompt 1**

> Hãy phân tích các thực thể cần thiết cho hệ thống Rikkei Care, tập trung vào giá dịch vụ, phụ phí ngoài giờ và quyền lợi thành viên.

**Prompt 2**

> Hãy liệt kê Primary Key, Foreign Key và các thuộc tính quan trọng của từng thực thể.

---

## 7. Thiết kế ERD

- Hình ERD được lưu tại: `docs/erd_diagram.png`
- Mã Mermaid được lưu tại: `docs/erd_diagram.mmd`

Prompt đã sử dụng:

**Prompt 1**

> Hãy tạo mã Mermaid ERD cho các thực thể, bao gồm đầy đủ PK, FK và quan hệ.

**Prompt 2**

> Hãy kiểm tra và bổ sung các quan hệ còn thiếu giữa `SPECIALTY`, `SERVICE`, `CLINIC` và `QUEUE_TICKET`.

---

## 8. Phân tích lỗi AI và cách hiệu chỉnh

### Phần 1
AI ban đầu chỉ tách bảo hiểm và thanh toán, nhưng vẫn để việc gửi thông báo trong service chính.

**Cách sửa:** Yêu cầu thêm `NotificationService` để tuân thủ OCP.

### Phần 2
AI ban đầu ghi JSON lỗi trực tiếp trong filter, làm lặp code.

**Cách sửa:** Chuyển việc tạo response lỗi sang `AuthenticationEntryPoint`.

### Phần 3
AI ban đầu chỉ tạo tên thực thể mà chưa có PK, FK và thuộc tính.

**Cách sửa:** Yêu cầu AI bổ sung đầy đủ cấu trúc bảng và quan hệ.

---

## 9. Kết luận
AI giúp phân tích, đề xuất kiến trúc và sinh mã nhanh hơn. Tuy nhiên, kết quả vẫn cần được kiểm tra, phản biện và chỉnh sửa trước khi sử dụng.

Việc chia bài toán thành nhiều prompt nhỏ giúp kết quả rõ ràng và chính xác hơn so với dùng một prompt duy nhất.