# Code đồ án quản lý phòng gym và PT Java Spring Boot

Đồ án CNTT quản lý phòng gym Java Spring Boot: hội viên, gói tập, lịch PT chống trùng giờ, chỉ số cơ thể, doanh thu, kèm báo cáo Word 26 trang và slide.

![Sơ đồ Use Case](https://hotrolaptrinh.github.io/img/w011-v2/preview-so-do-use-case.webp)

> Repo giới thiệu đề tài W011. Mã nguồn đầy đủ không công khai tại đây; xem ảnh giao diện, video demo, tài liệu và điều kiện bàn giao tại trang sản phẩm.

## Đề tài giải quyết gì?

Phần mềm hỗ trợ vận hành nghiệp vụ chính trên một giao diện web, có phân quyền, tìm kiếm, lọc, kiểm tra dữ liệu và báo cáo. Đã kiểm thử đầy đủ các chức năng chính, chương trình vận hành ổn định.

## Chức năng chính

- Hội viên, gói tập, ngày hết hạn và gia hạn
- Đặt, sửa, hủy buổi PT, chặn trùng lịch huấn luyện viên
- Theo dõi cân nặng, mỡ, cơ và tiến độ hội viên
- Cảnh báo gói sắp hết hạn và thống kê doanh thu
- Đăng nhập quản trị, nhân viên

## Công nghệ

- Java 17+, Spring Boot, Thymeleaf, SQL schema/seed
- Dữ liệu mẫu và hướng dẫn cài đặt nằm trong gói bàn giao.

## Chạy chương trình

Chạy `mvn spring-boot:run`, mở `http://localhost:8080`.

Tài khoản theo vai trò được ghi trong hướng dẫn cài đặt kèm gói; khi triển khai cần đổi mật khẩu mặc định.

## Tài liệu kèm theo

Báo cáo Word 26 trang, slide 10 trang, 10 sơ đồ, 6 ảnh giao diện và dữ liệu mẫu.

## Xem demo và chi tiết

[W011 trên Hỗ Trợ Lập Trình](https://hotrolaptrinh.github.io/products/w011-quan-ly-phong-gym-pt/)

Từ khóa: code đồ án, đồ án CNTT, source code đồ án, báo cáo đồ án, code đồ án quản lý phòng gym và pt java spring boot.

## Code mẫu minh họa

Thư mục [`examples/`](examples/) chứa code mẫu Java (Spring Boot) minh họa cấu trúc một đồ án quản lý: model/entity, controller, service/repository, route và đăng nhập ở mức khung. Đây là code mẫu để tham khảo cách tổ chức thư mục và đặt tên, không phải source đầy đủ của sản phẩm. Bản đầy đủ kèm báo cáo Word, slide, sơ đồ và hướng dẫn cài đặt xem ở bảng sản phẩm phía trên hoặc tại [hotrolaptrinh.github.io](https://hotrolaptrinh.github.io/).
