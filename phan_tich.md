
## Xác định cấp độ log phù hợp

- INFO:
    - Dùng cho các hoạt động diễn ra bình thường của hệ thống.
    - Trường hợp áp dụng mã giảm giá thành công cho người dùng.
    - Giúp theo dõi luồng xử lý mà không phải là cảnh báo hay lỗi.

- WARN:
    - Dùng cho các lỗi nghiệp vụ hoặc dữ liệu đầu vào không hợp lệ.
    - Trường hợp người dùng nhập mã giảm giá hết hạn hoặc mã không hợp lệ.
    - Hệ thống vẫn hoạt động bình thường, không cần can thiệp kỹ thuật khẩn cấp.

- ERROR:
    - Dùng cho các lỗi hệ thống nghiêm trọng.
    - Ví dụ: lỗi kết nối cơ sở dữ liệu, lỗi logic xử lý, lỗi service bên ngoài.
    - Cần được kiểm tra và xử lý sớm bởi đội phát triển.