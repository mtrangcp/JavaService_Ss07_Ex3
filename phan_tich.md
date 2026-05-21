1. Input/Output hệ thống
- Input: Tham số truyền vào các hàm nghiệp vụ (số tiền, số tài khoản, chuỗi mã `otp`).
- Output:
    + Hợp lệ (Có OTP chính xác): Cho phép hàm gốc chạy và trả về chuỗi thành công.
    + Không hợp lệ (OTP null, rỗng hoặc sai): Chặn và ném ra ngoại lệ `IllegalArgumentException` hoặc
`RuntimeException` kèm thông báo lỗi.

2. Tại sao dùng Custom Annotation tối ưu hơn quét theo tên hàm?
- Chính xác tuyệt đối (Tránh bẫy đặt tên): Quét theo tên hàm (ví dụ: `withdraw*`, `transfer*`) rất dễ sót 
nếu sau này dev đặt tên hàm mới là `sendMoneyToFriend()`. Dùng Annotation `@RequiresOTP` giúp đánh dấu trực tiếp, 
hàm tên gì cũng được, cứ có annotation là được bảo mật.
- Tính tường minh (Explicit): Đọc code service, thấy `@RequiresOTP` là hiểu hàm này cần OTP, 
không cần phải tìm cấu hình Pointcut ở file khác.
- Linh hoạt: Kiểm soát được từng hàm riêng lẻ thay vì ép buộc cả một package hoặc cả một class phải tuân theo.
