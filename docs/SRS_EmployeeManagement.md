# TÀI LIỆU ĐẶC TẢ YÊU CẦU PHẦN MỀM

## Mini Project Quản Lý Nhân Viên Employee Management RESTful API

### 1. Giới thiệu

#### 1.1 Mục đích
Tài liệu này mô tả các yêu cầu phần mềm của mini project Employee Management RESTful API được xây dựng cho môn Java Web Service. Hệ thống cung cấp các API để quản lý thông tin nhân viên và áp dụng các kỹ thuật như Spring Boot, H2 In-Memory Database, AOP Logging, SLF4J Logging và Unit Test.

#### 1.2 Phạm vi
Hệ thống hỗ trợ quản lý nhân viên thông qua RESTful API, bao gồm:
- Lấy danh sách toàn bộ nhân viên
- Lấy thông tin chi tiết nhân viên theo ID
- Thêm mới nhân viên
- Cập nhật thông tin nhân viên
- Xóa nhân viên

Ngoài ra hệ thống còn bao gồm:
- Lưu trữ dữ liệu bằng H2 In-Memory Database
- Ghi log bằng AOP cho controller và service
- Ghi log có cấu trúc với SLF4J theo 3 mức INFO, WARN, ERROR
- Kiểm thử unit test cho service và controller

#### 1.3 Đối tượng sử dụng tài liệu
Tài liệu này dành cho:
- Giảng viên chấm bài
- Sinh viên thực hiện đề tài
- Người kiểm thử hệ thống

#### 1.4 Thuật ngữ và viết tắt
- API: Giao diện lập trình ứng dụng
- REST: Kiến trúc dịch vụ web RESTful
- JPA: Java Persistence API
- AOP: Aspect-Oriented Programming
- H2: Cơ sở dữ liệu quan hệ gọn nhẹ chạy trong bộ nhớ
- SRS: Software Requirements Specification

### 2. Mô tả tổng quan

#### 2.1 Góc nhìn sản phẩm
Ứng dụng là một dịch vụ backend độc lập được xây dựng bằng Spring Boot. Hệ thống cung cấp các endpoint RESTful để quản lý nhân viên và lưu dữ liệu trên H2 In-Memory Database. Ứng dụng phục vụ mục tiêu học tập và tập trung vào thiết kế API, xử lý dữ liệu, logging và kiểm thử.

#### 2.2 Chức năng chính
Các chức năng chính của hệ thống:
- Trả về danh sách toàn bộ nhân viên
- Trả về thông tin nhân viên theo ID
- Tạo mới nhân viên với ID tự động tăng
- Cập nhật đầy đủ thông tin nhân viên theo ID
- Xóa nhân viên theo ID
- Ghi log khi controller nhận request
- Ghi log kết quả trả về của service
- Đo và ghi log thời gian thực thi của controller

#### 2.3 Đặc điểm người dùng
Người dùng chính:
- Sinh viên dùng Postman để kiểm thử API
- Giảng viên đánh giá chức năng và chất lượng code

Người dùng cần có kiến thức cơ bản về HTTP method, JSON và cách kiểm thử REST API.

#### 2.4 Môi trường hoạt động
- Hệ điều hành: Windows
- Java: phiên bản 17
- Framework: Spring Boot
- Build tool: Gradle
- Cơ sở dữ liệu: H2 In-Memory Database
- IDE: IntelliJ IDEA
- Công cụ kiểm thử API: Postman

#### 2.5 Ràng buộc
- Hệ thống sử dụng database trong bộ nhớ nên dữ liệu sẽ bị mất khi ứng dụng dừng.
- Ứng dụng phải tuân theo công nghệ và cấu trúc được yêu cầu trong đề bài.
- Hệ thống chỉ là backend, không có giao diện người dùng web.

#### 2.6 Giả định và phụ thuộc
- Máy có cài Java 17
- Project có Gradle Wrapper để chạy độc lập
- Các dependency được tải từ Maven Central
- Có Postman để kiểm thử thủ công các API

### 3. Yêu cầu chức năng

#### 3.1 Quản lý nhân viên

##### FR-1: Lấy danh sách nhân viên
- Mô tả: Hệ thống phải trả về toàn bộ danh sách nhân viên hiện có.
- Method: GET
- Endpoint: `/api/employees`
- Kết quả thành công: `200 OK`

##### FR-2: Lấy nhân viên theo ID
- Mô tả: Hệ thống phải trả về thông tin nhân viên ứng với ID được truyền vào.
- Method: GET
- Endpoint: `/api/employees/{id}`
- Kết quả thành công: `200 OK`
- Kết quả lỗi: `404 Not Found` nếu không tồn tại nhân viên

##### FR-3: Thêm mới nhân viên
- Mô tả: Hệ thống phải tạo mới một nhân viên từ dữ liệu request body và tự động sinh ID.
- Method: POST
- Endpoint: `/api/employees`
- Kết quả thành công: `201 Created`
- Kết quả lỗi: `400 Bad Request` nếu dữ liệu đầu vào không hợp lệ

##### FR-4: Cập nhật nhân viên
- Mô tả: Hệ thống phải cập nhật toàn bộ thông tin nhân viên theo ID.
- Method: PUT
- Endpoint: `/api/employees/{id}`
- Kết quả thành công: `200 OK`
- Kết quả lỗi: `404 Not Found` nếu không tồn tại nhân viên

##### FR-5: Xóa nhân viên
- Mô tả: Hệ thống phải xóa nhân viên theo ID.
- Method: DELETE
- Endpoint: `/api/employees/{id}`
- Kết quả thành công: `204 No Content`
- Kết quả lỗi: `404 Not Found` nếu không tồn tại nhân viên

#### 3.2 Yêu cầu về logging

##### FR-6: Ghi log request vào controller
Hệ thống phải ghi log ở mức INFO mỗi khi controller nhận request.

##### FR-7: Ghi log khi không tìm thấy nhân viên
Hệ thống phải ghi log ở mức WARN khi truy vấn theo ID nhưng không tìm thấy nhân viên.

##### FR-8: Ghi log lỗi ngoại lệ
Hệ thống phải ghi log ở mức ERROR trong các khối catch khi xảy ra lỗi ngoài dự kiến.

##### FR-9: AOP Before Advice
Hệ thống phải log tên method trong controller trước khi method được thực thi.

##### FR-10: AOP AfterReturning Advice
Hệ thống phải log kết quả trả về của các method trong service sau khi thực thi thành công.

##### FR-11: AOP Around Advice
Hệ thống phải đo và log thời gian thực thi của method controller theo đơn vị milliseconds.

### 4. Yêu cầu phi chức năng

#### 4.1 Hiệu năng
- Hệ thống phải phản hồi nhanh cho các thao tác CRUD trong điều kiện demo thông thường.
- Thời gian thực thi của controller phải được theo dõi qua log.

#### 4.2 Độ tin cậy
- Hệ thống phải trả về đúng HTTP status code cho từng tình huống thành công hoặc lỗi.
- Chức năng CRUD phải hoạt động nhất quán trong suốt thời gian ứng dụng chạy.

#### 4.3 Khả năng bảo trì
- Mã nguồn phải được tách lớp rõ ràng thành controller, service, repository, model, exception và aspect.
- Unit test phải bao phủ các hành vi quan trọng của service và controller.

#### 4.4 Khả năng sử dụng
- API phải dễ kiểm thử bằng Postman.
- Dữ liệu request và response sử dụng JSON chuẩn. Hệ thống cũng hỗ trợ XML thông qua Jackson XML.

#### 4.5 Bảo mật
- Mini project này không yêu cầu xác thực hoặc phân quyền người dùng.

### 5. Yêu cầu dữ liệu

#### 5.1 Thực thể Employee

| Thuộc tính | Kiểu dữ liệu | Mô tả |
| --- | --- | --- |
| id | Long | Mã định danh nhân viên, tự động tăng |
| fullName | String | Họ và tên nhân viên, bắt buộc |
| department | String | Tên phòng ban, bắt buộc |
| salary | Double | Mức lương, phải lớn hơn 0 |

#### 5.2 Luật kiểm tra dữ liệu
- `fullName` không được để trống
- `department` không được để trống
- `salary` không được null
- `salary` phải lớn hơn 0

### 6. Yêu cầu giao diện ngoài

#### 6.1 Danh sách API

| Method | Endpoint | Mô tả | Thành công | Lỗi |
| --- | --- | --- | --- | --- |
| GET | `/api/employees` | Lấy toàn bộ nhân viên | 200 | - |
| GET | `/api/employees/{id}` | Lấy nhân viên theo ID | 200 | 404 |
| POST | `/api/employees` | Thêm mới nhân viên | 201 | 400 |
| PUT | `/api/employees/{id}` | Cập nhật nhân viên | 200 | 404 |
| DELETE | `/api/employees/{id}` | Xóa nhân viên | 204 | 404 |

#### 6.2 Ví dụ request body

```json
{
  "fullName": "Nguyen Van A",
  "department": "Engineering",
  "salary": 15000000
}
```

### 7. Yêu cầu cơ sở dữ liệu

Ứng dụng sử dụng H2 In-Memory Database với cấu hình:

- JDBC URL: `jdbc:h2:mem:employeedb`
- Driver: `org.h2.Driver`
- Username: `sa`
- Password: để trống
- Hibernate DDL mode: `create-drop`
- H2 Console Path: `/h2-console`

Vì là database trong bộ nhớ nên toàn bộ dữ liệu sẽ được tạo mới khi ứng dụng khởi động lại.

### 8. Yêu cầu kiểm thử

#### 8.1 Unit test cho service
- Lấy danh sách nhân viên trả về dữ liệu không rỗng
- Lấy nhân viên theo ID khi tồn tại
- Ném exception khi ID không tồn tại
- Thêm mới nhân viên thành công
- Xóa nhân viên thành công

#### 8.2 Unit test cho controller
- GET tất cả nhân viên trả về HTTP 200
- GET nhân viên theo ID trả về HTTP 200 khi tồn tại
- GET nhân viên theo ID trả về HTTP 404 khi không tồn tại
- POST nhân viên trả về HTTP 201 khi tạo thành công

#### 8.3 Kiểm thử thủ công bằng Postman
Các tình huống cần kiểm thử:
1. GET all employees
2. GET employee by id thành công
3. GET employee by id không tìm thấy
4. POST thêm nhân viên
5. PUT cập nhật nhân viên
6. PUT không tìm thấy nhân viên
7. DELETE xóa thành công
8. DELETE không tìm thấy nhân viên
9. Chụp màn hình console log hiển thị AOP log

### 9. Cấu trúc project

```text
src/main/java/com/example/employeemanagement/
  aspect/
  controller/
  exception/
  model/
  repository/
  service/
  EmployeeManagementApplication.java

src/main/resources/
  application.properties
  data.sql

src/test/java/com/example/employeemanagement/
  controller/
  service/
```

### 10. Kết luận
Hệ thống Employee Management RESTful API đáp ứng các yêu cầu của đề bài về CRUD, H2 database, AOP logging, SLF4J logging và unit test. Project phù hợp để nộp bài và kiểm thử thủ công bằng Postman.
