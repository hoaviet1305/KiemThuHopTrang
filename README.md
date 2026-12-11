# KTPM-Nh-m-12 — Hệ thống Học tập Tương tác QLHV (Bản v2 đã sửa lỗi biên dịch & đổi cổng 8081)

## Cách mở và chạy trên Visual Studio Code (VS Code)
1. Giải nén tệp `KTPM-Nh-m-12-Full-Web-v2.zip` và mở thư mục **`KTPM-Nh-m-12-main`** bằng VS Code (`File -> Open Folder...`).
2. Mở tệp `src/main/java/com/example/demo/DemoApplication.java` và nhấn nút **Run** phía trên hàm `main` (hoặc chạy `.\mvnw.cmd spring-boot:run` bên trong thư mục `KTPM-Nh-m-12-main`).
3. Truy cập trình duyệt tại:
   - **Trang chủ học viên:** `http://localhost:8081`
   - **Trang quản trị (CMS):** `http://localhost:8081/admin` (Tài khoản: `admin` / `admin123`)
   - **H2 Database Console:** `http://localhost:8081/h2-console`

## Chạy kiểm thử hộp trắng trên máy khác

### Yêu cầu

- Git
- JDK 17 trở lên; đặt `JAVA_HOME` trỏ tới JDK
- Node.js 18 trở lên và npm
- VS Code Extension Pack for Java nếu muốn chạy/xem test Java trong Testing Explorer

### Clone dự án

```bash
git clone https://github.com/hoaviet1305/KiemThuHopTrang.git
cd KiemThuHopTrang
npm ci
```

### Chạy test trên Windows PowerShell

```powershell
java -version
node --version
.\mvnw.cmd test
npm.cmd test
```

### Chạy test trên macOS/Linux

```bash
java -version
node --version
./mvnw test
npm test
```

Test Java dùng H2 in-memory, không cần cài SQL Server. Jest tự tạo báo cáo coverage ở `coverage/lcov-report/index.html`; JaCoCo ở `target/site/jacoco/index.html` sau lệnh `mvnw test`.

Trong VS Code, mở thư mục đã clone, chạy `Developer: Reload Window`, mở Testing Explorer hoặc chọn `Tasks: Run Task` rồi chạy `Test Java (JUnit)`, `Test JavaScript (Jest)` hay `Chay tat ca test`.
