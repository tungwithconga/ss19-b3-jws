Phần 1 – Phân tích logic
Trong hệ thống hiện tại, RefreshTokenService và RefreshTokenRepository thường chỉ hỗ trợ các thao tác cơ bản như:

Tạo mới Refresh Token khi người dùng đăng nhập.

Xóa một Refresh Token cụ thể khi người dùng đăng xuất.

Hạn chế:

Đăng xuất trên một thiết bị không ảnh hưởng đến các thiết bị khác: Nếu người dùng đăng nhập trên nhiều thiết bị, việc
xóa một token không vô hiệu hóa các token khác. Điều này tạo ra nguy cơ bảo mật khi thiết bị bị mất hoặc bị đánh cắp.

Không có định danh thiết bị (deviceId): Hệ thống không biết token nào thuộc về thiết bị nào, dẫn đến khó quản lý chính
xác.

Không có cơ chế dọn dẹp tự động: Các Refresh Token hết hạn vẫn tồn tại trong database, gây lãng phí tài nguyên và tiềm
ẩn rủi ro nếu bị khai thác.

Thiếu linh hoạt trong logout: Người dùng không thể chọn đăng xuất toàn bộ thiết bị, chỉ có thể đăng xuất phiên hiện tại.

Phương án cải tiến:

Thêm deviceId vào RefreshToken entity để định danh duy nhất mỗi thiết bị/phiên.

Cải tiến createRefreshToken: Khi tạo token mới, gán deviceId (UUID hoặc lấy từ request header).

Logout linh hoạt:

/api/auth/logout → vô hiệu hóa token theo deviceId.

/api/auth/logoutAllDevices → vô hiệu hóa tất cả token theo userId.

Tự động dọn dẹp: Xây dựng hàm trong service để xóa token hết hạn định kỳ, đảm bảo database sạch và an toàn.