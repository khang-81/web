# Restaurant API Server

Server Java Spring Boot cho ứng dụng quản lý nhà hàng.

## Yêu cầu

- Java 17 hoặc cao hơn
- Maven 3.6+

## Cài đặt và Chạy

### 1. Cài đặt dependencies

```bash
cd server
mvn clean install
```

### 2. Chạy server

```bash
mvn spring-boot:run
```

Hoặc nếu đã build:

```bash
java -jar target/restaurant-api-1.0.0.jar
```

Server sẽ chạy tại: `http://localhost:8080`

## API Endpoints

### Authentication

- `POST /api/auth/register` - Đăng ký tài khoản mới
- `POST /api/auth/login` - Đăng nhập

### Menu

- `GET /api/menus` - Lấy danh sách menu (có thể filter theo category)
- `GET /api/menus/{id}` - Lấy chi tiết menu
- `POST /api/menus` - Tạo menu mới
- `PUT /api/menus/{id}` - Cập nhật menu
- `DELETE /api/menus/{id}` - Xóa menu

### Orders

- `POST /api/orders` - Tạo đơn hàng mới
- `GET /api/orders` - Lấy danh sách đơn hàng
- `GET /api/orders/{id}` - Lấy chi tiết đơn hàng
- `PUT /api/orders/{id}/status` - Cập nhật trạng thái đơn hàng

### Bookings

- `POST /api/bookings` - Tạo booking mới
- `GET /api/bookings` - Lấy danh sách bookings
- `GET /api/bookings/{id}` - Lấy chi tiết booking

### Users

- `GET /api/users/{id}` - Lấy thông tin user
- `PUT /api/users/{id}` - Cập nhật thông tin user

## Database

Server sử dụng H2 in-memory database cho development. Database sẽ tự động tạo khi chạy và reset mỗi lần restart.

Để xem database console:
- Truy cập: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:restaurantdb`
- Username: `sa`
- Password: (để trống)

## Cấu hình

File cấu hình: `src/main/resources/application.properties`

- Port: 8080 (có thể thay đổi)
- CORS: Đã cấu hình cho `http://localhost:5173` (Vite default port)

## Lưu ý

- Authentication hiện tại sử dụng Base64 token đơn giản (không phải JWT)
- Password chưa được hash (nên hash trong production)
- User ID mặc định là 1 cho các API cần authentication (nên implement JWT)

## Chuyển sang MySQL/PostgreSQL

Để chuyển sang database thật, cập nhật `application.properties`:

```properties
# MySQL
spring.datasource.url=jdbc:mysql://localhost:3306/restaurantdb
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect

# PostgreSQL
spring.datasource.url=jdbc:postgresql://localhost:5432/restaurantdb
spring.datasource.username=postgres
spring.datasource.password=yourpassword
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

Và thêm dependency tương ứng vào `pom.xml`.

