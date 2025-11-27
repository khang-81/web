# Hướng dẫn Deploy Local - Full Stack

Hướng dẫn chạy cả Frontend (Vue.js) và Backend (Spring Boot) trên local.

## Yêu cầu

### Backend
- Java 17 hoặc cao hơn
- Maven 3.6+

### Frontend
- Node.js 16+ và npm

## Bước 1: Chạy Backend Server

### 1.1. Cài đặt dependencies

```bash
cd server
mvn clean install
```

### 1.2. Chạy server

```bash
mvn spring-boot:run
```

Server sẽ chạy tại: **http://localhost:8080**

Bạn có thể kiểm tra bằng cách truy cập:
- API Health: http://localhost:8080/api/menus
- H2 Console: http://localhost:8080/h2-console

### 1.3. Kiểm tra H2 Database (Optional)

1. Truy cập: http://localhost:8080/h2-console
2. JDBC URL: `jdbc:h2:mem:restaurantdb`
3. Username: `sa`
4. Password: (để trống)
5. Click "Connect"

## Bước 2: Chạy Frontend Client

### 2.1. Cài đặt dependencies

```bash
cd client
npm install
```

### 2.2. Tạo file .env.local (nếu chưa có)

File `.env.local` đã được tạo sẵn với cấu hình:
```
VITE_API_URL=http://localhost:8080/api
```

### 2.3. Chạy development server

```bash
npm run dev
```

Frontend sẽ chạy tại: **http://localhost:5173** (hoặc port khác nếu 5173 đã được sử dụng)

## Bước 3: Kiểm tra kết nối

1. Mở trình duyệt: http://localhost:5173
2. Đăng ký tài khoản mới
3. Đăng nhập
4. Xem menu, thêm vào giỏ hàng, đặt hàng

## API Endpoints

### Authentication
- `POST /api/auth/register` - Đăng ký
- `POST /api/auth/login` - Đăng nhập

### Menu
- `GET /api/menus` - Lấy danh sách menu
- `GET /api/menus/{id}` - Lấy chi tiết menu
- `POST /api/menus` - Tạo menu mới (Admin)
- `PUT /api/menus/{id}` - Cập nhật menu (Admin)
- `DELETE /api/menus/{id}` - Xóa menu (Admin)

### Orders
- `POST /api/orders` - Tạo đơn hàng
- `GET /api/orders` - Lấy danh sách đơn hàng
- `GET /api/orders/{id}` - Lấy chi tiết đơn hàng

### Bookings
- `POST /api/bookings` - Tạo booking
- `GET /api/bookings` - Lấy danh sách bookings

### Users
- `GET /api/users/{id}` - Lấy thông tin user
- `PUT /api/users/{id}` - Cập nhật thông tin user

## Troubleshooting

### Backend không chạy được

1. **Kiểm tra Java version:**
   ```bash
   java -version
   ```
   Phải là Java 17+

2. **Kiểm tra port 8080:**
   ```bash
   # Windows
   netstat -ano | findstr :8080
   
   # Linux/Mac
   lsof -i :8080
   ```
   Nếu port đã được sử dụng, thay đổi trong `application.properties`:
   ```properties
   server.port=8081
   ```

3. **Xóa và build lại:**
   ```bash
   cd server
   mvn clean
   mvn install
   mvn spring-boot:run
   ```

### Frontend không kết nối được với Backend

1. **Kiểm tra Backend đang chạy:**
   - Truy cập: http://localhost:8080/api/menus
   - Phải thấy JSON response

2. **Kiểm tra CORS:**
   - Đảm bảo `CorsConfig.java` đã cấu hình đúng port frontend
   - Mặc định: `http://localhost:5173`

3. **Kiểm tra file .env.local:**
   ```bash
   cat client/.env.local
   ```
   Phải có: `VITE_API_URL=http://localhost:8080/api`

4. **Restart frontend:**
   ```bash
   # Dừng server (Ctrl+C)
   # Chạy lại
   npm run dev
   ```

### Lỗi CORS

Nếu gặp lỗi CORS, kiểm tra:
1. Backend `CorsConfig.java` có cấu hình đúng origin
2. Frontend đang chạy ở port nào (check terminal khi chạy `npm run dev`)
3. Cập nhật `CorsConfig.java` nếu port khác

### Database không có dữ liệu

Server tự động tạo sample data khi khởi động lần đầu. Nếu không có:
1. Restart server
2. Hoặc thêm dữ liệu thủ công qua H2 Console

## Cấu trúc Project

```
project2/
├── client/          # Vue.js Frontend
│   ├── src/
│   │   ├── pages/
│   │   ├── components/
│   │   ├── store/
│   │   └── utils/
│   └── package.json
│
└── server/          # Spring Boot Backend
    ├── src/
    │   └── main/
    │       ├── java/com/restaurant/
    │       │   ├── controller/
    │       │   ├── entity/
    │       │   ├── repository/
    │       │   └── dto/
    │       └── resources/
    │           └── application.properties
    └── pom.xml
```

## Lưu ý

1. **Database**: Hiện tại dùng H2 in-memory, dữ liệu sẽ mất khi restart server
2. **Authentication**: Token đơn giản (Base64), chưa dùng JWT
3. **Password**: Chưa hash password (nên hash trong production)
4. **User ID**: Mặc định dùng user ID = 1 (nên implement JWT để lấy từ token)

## Next Steps

- [ ] Implement JWT authentication
- [ ] Hash passwords với BCrypt
- [ ] Chuyển sang MySQL/PostgreSQL
- [ ] Thêm validation cho các API
- [ ] Thêm error handling tốt hơn
- [ ] Thêm unit tests

