Input: Biến withdrawAmount (kiểu Long hoặc Integer) gửi từ Request.

Output:

true: Nếu số tiền $\geq 50.000$ và $withdrawAmount \pmod{10.000} = 0$.

false: Nếu số tiền $< 50.000$, hoặc không chia hết cho $10.000$, hoặc bị null.

Thay vì viết if-else trong Controller, ta tạo một Annotation tên là @MultipleOfTen. Spring Validation sẽ tự động gọi Class xử lý logic để kiểm tra trước khi dữ liệu chạm vào Controller

KIỂM TRA (giá trị value):
1. Nếu value == null:
    - Trả về true (Vì @NotNull sẽ đảm nhiệm việc bắt lỗi null riêng biệt).
2. Nếu value < 50000:
    - Trả về false.
3. Nếu value chia cho 10000 có số dư khác 0:
    - Trả về false.
4. Còn lại:
    - Trả về true (Hợp lệ).
      KẾT THÚC.