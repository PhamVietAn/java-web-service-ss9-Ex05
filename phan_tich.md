# Phân tích: JSON Log & MDC trong hệ thống Microservices

- JSON log dễ parse hơn text log:
    - Với text log, ELK/Datadog phải dùng regex để bóc tách dữ liệu, dễ sai và khó bảo trì.
    - Với JSON log, các trường như timestamp, level, logger, message, requestId, errorCode được tách sẵn thành key-value nên hệ thống monitor có thể lọc, tìm kiếm và vẽ biểu đồ dễ dàng.

- JSON log hỗ trợ truy vết và thống kê tốt hơn:
    - Khi mỗi dòng log đều có requestId, ta có thể tìm toàn bộ log thuộc cùng một request trong nhiều service khác nhau.
    - Các hệ thống monitor có thể thống kê số lượng ERROR theo thời gian, theo service, theo requestId hoặc theo loại lỗi mà không cần đọc log thủ công.