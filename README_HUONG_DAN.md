# Quản lý điểm và sinh viên

Ứng dụng desktop Java Swing dùng Apache NetBeans Ant, kết nối MySQL để quản lý sinh viên, lớp/khoa, môn học, giảng viên, tài khoản và điểm theo lớp học phần.

## Công nghệ và yêu cầu

- JDK 22 trở lên (project được cấu hình biên dịch source/target Java 22).
- MySQL 8.0 trở lên.
- Apache NetBeans để mở và chạy project.
- MySQL Connector/J và AbsoluteLayout được khai báo trong project; không cần cài thêm thư viện Excel.

## Chức năng

- Đăng nhập bằng tài khoản trong cơ sở dữ liệu; mật khẩu được lưu/đối chiếu bằng SHA-256 và tài khoản có thể bật/tắt.
- Phân quyền cho `ADMIN`, `GIAO_VU` và `GIANG_VIEN`. Giảng viên chỉ xem lớp học phần được phân công; quản lý danh mục và tài khoản dành cho các vai trò nghiệp vụ/quản trị tương ứng.
- Phân quyền thao tác: `ADMIN` quản lý toàn bộ; `GIAO_VU` quản lý hồ sơ sinh viên và điểm nhưng chỉ xem cấu trúc khoa/lớp/môn; `GIANG_VIEN` chỉ xem hồ sơ và danh mục, được nhập/cập nhật điểm trong lớp học phần mình phụ trách. Chỉ quản trị được quản lý tài khoản và danh sách giảng viên. Các thao tác đều có kiểm tra quyền ở phần xử lý, ngoài việc ẩn/khóa nút trên giao diện.
- Trang chủ hiển thị học kỳ, số lượng sinh viên/lớp/môn/giảng viên và danh sách sinh viên GPA cao.
- Tra cứu và quản lý sinh viên, khoa/lớp, môn học, giảng viên, tài khoản.
- Nhập và xuất dữ liệu dạng CSV UTF-8 có BOM (mở được bằng Excel). Các màn hình có nút “Excel” thực tế đọc/ghi CSV.
- Quản lý điểm chuyên cần, giữa kỳ, cuối kỳ; tính điểm tổng kết theo trọng số môn và quy đổi điểm chữ/hệ 4.
- In báo cáo bảng điểm và trang chủ; xuất báo cáo ra CSV.
- Học kỳ đã đóng sổ thì không cho thêm/sửa điểm; điều kiện này được kiểm tra ở ứng dụng và trigger trong cơ sở dữ liệu.

## Cài đặt cơ sở dữ liệu

1. Khởi động MySQL 8.
2. Mở `QLDiem_schema.sql` trong MySQL Workbench và chạy để tạo schema `qldiem`.
   **Lưu ý:** file bắt đầu bằng `DROP DATABASE IF EXISTS qldiem`, do đó sẽ xóa dữ liệu cũ trong database `qldiem`. Sao lưu trước nếu cần giữ dữ liệu.
3. Chạy tiếp `seed_demo_data.sql` để nạp dữ liệu mẫu cho khoa/ngành, khóa học, lớp, sinh viên, giảng viên, môn học, học kỳ, chương trình đào tạo, điểm danh, điểm và tài khoản.
4. Tài khoản sau khi nạp dữ liệu mẫu:
   - Quản trị: `admin` / `admin123`
   - Giáo vụ: `giaovu` / `giaovu123`
   - Giảng viên GV001: `giangvien` / `giangvien123` (lớp `LHP_CS101_261`, `LHP_CS103_261`)
   - Giảng viên GV002: `giangvien2` / `giangvien123` (lớp `LHP_CS102_261`)
   - Giảng viên GV003: `giangvien3` / `giangvien123` (lớp `LHP_BA101_261`)

Các tài khoản và sinh viên trên chỉ dành cho chạy thử. Hãy đổi hoặc xóa mật khẩu mẫu trước khi dùng dữ liệu thật. Dữ liệu mẫu được tạo bằng `INSERT IGNORE` để có thể nạp lại; cấu trúc schema có lệnh xóa database, nên chỉ chạy lại schema khi đã sao lưu dữ liệu cần giữ.

## Mở và chạy ứng dụng

1. Đăng ký JDK 22 trong NetBeans tại **Tools > Java Platforms** nếu chưa có. Project đang chọn platform `JDK_22`.
2. Mở thư mục project trong Apache NetBeans và kiểm tra cấu hình kết nối MySQL bên dưới.
3. Chọn **Run Project**. Lớp khởi chạy là `project_qldiem.Project_QLDiem`.

Có thể chạy bản đóng gói sau khi build từ thư mục `dist`:

```powershell
java -jar .\Project_QLDiem.jar
```

JAR được biên dịch cho Java 22 nên máy chạy ứng dụng cũng cần JDK/JRE 22 trở lên.

Giữ thư mục `dist\lib` cùng với JAR khi phân phối ứng dụng.

## Cấu hình kết nối MySQL

Mặc định ứng dụng kết nối tới `jdbc:mysql://localhost:3306/qldiem` bằng tài khoản `root` không mật khẩu. Có thể cấu hình bằng system properties của JVM hoặc biến môi trường; system properties được ưu tiên nếu cùng khai báo:

| Thông tin | JVM system property | Biến môi trường | Mặc định |
|---|---|---|---|
| JDBC URL | `qldiem.url` | `QLDIEM_DB_URL` | `jdbc:mysql://localhost:3306/qldiem` |
| Tên đăng nhập | `qldiem.user` | `QLDIEM_DB_USER` | `root` |
| Mật khẩu | `qldiem.password` | `QLDIEM_DB_PASSWORD` | chuỗi rỗng |

Ví dụ VM Options trong NetBeans:

```text
-Dqldiem.user=root -Dqldiem.password=MAT_KHAU_MYSQL -Dqldiem.url=jdbc:mysql://localhost:3306/qldiem?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Ho_Chi_Minh
```

Có thể đặt ba biến môi trường tương ứng nếu chạy ứng dụng ngoài NetBeans. MySQL cần cho phép tài khoản đã cấu hình kết nối tới database `qldiem`.

## Định dạng file CSV nhập dữ liệu

Dùng một dòng cho mỗi bản ghi. Có thể có dòng tiêu đề tương ứng với tên cột; giữ nguyên thứ tự cột. Ngày sinh dùng định dạng `yyyy-MM-dd`. Dữ liệu nhập được lưu theo từng đợt; nếu có dòng lỗi, đợt nhập sẽ bị hủy.

| Màn hình | Các cột CSV theo thứ tự |
|---|---|
| Sinh viên | Mã SV, họ tên, giới tính (`NAM`/`NU`/`KHAC`), ngày sinh, email, số điện thoại, địa chỉ, mã lớp, trạng thái (`DANG_HOC`/`BAO_LUU`/`THOI_HOC`/`TOT_NGHIEP`) |
| Giảng viên | Mã GV, họ tên, email, số điện thoại |
| Môn học | Mã môn, tên môn, số tín chỉ, tổng số buổi, trọng số chuyên cần, trọng số giữa kỳ, trọng số cuối kỳ |
| Tài khoản | Tên đăng nhập, mật khẩu dạng rõ để nhập (ứng dụng tự băm SHA-256), vai trò (`ADMIN`/`GIAO_VU`/`GIANG_VIEN`), mã GV; để trống mã GV nếu không phải giảng viên |
| Bảng điểm | Mã SV, điểm chuyên cần, điểm giữa kỳ, điểm cuối kỳ, cấm thi (`Có`/`Không` hoặc `1`/`0`) |

Với điểm, chọn học kỳ và lớp học phần trong ứng dụng trước khi nhập. Sinh viên trong file phải tồn tại trong database. Không nhập mật khẩu dạng băm vào CSV tài khoản; tính năng nhập nhận mật khẩu dạng rõ và tự băm trước khi lưu.

## Giới hạn hiện tại

- Môn học mới được tạo từ form mặc định 3 tín chỉ; form chưa có trường nhập số tín chỉ. Có thể sửa trực tiếp trong database.
- Schema chưa có bảng đăng ký sinh viên vào từng lớp học phần. Danh sách bảng điểm hiện lấy sinh viên đang học; cần bổ sung mô hình đăng ký học phần để xác định chính xác danh sách theo từng lớp.
- Tự động cấm thi dựa trên điểm danh và quy trình xét tốt nghiệp chưa được triển khai hoàn chỉnh.
- Quy tắc quy đổi điểm lấy từ bảng `quy_doi_diem`; cập nhật bảng theo quy chế của trường.
