package com.example.demo.config;

import com.example.demo.model.*;
import com.example.demo.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Component
@Profile("!test")
public class DataInitializer implements CommandLineRunner {

    private final DanhMucRepository danhMucRepo;
    private final BaiHocRepository baiHocRepo;
    private final InteractiveLabRepository labRepo;
    private final TaiNguyenRepository taiNguyenRepo;
    private final TracNghiemRepository tracNghiemRepo;
    private final DapAnRepository dapAnRepo;

    public DataInitializer(DanhMucRepository danhMucRepo,
                           BaiHocRepository baiHocRepo,
                           InteractiveLabRepository labRepo,
                           TaiNguyenRepository taiNguyenRepo,
                           TracNghiemRepository tracNghiemRepo,
                           DapAnRepository dapAnRepo) {
        this.danhMucRepo = danhMucRepo;
        this.baiHocRepo = baiHocRepo;
        this.labRepo = labRepo;
        this.taiNguyenRepo = taiNguyenRepo;
        this.tracNghiemRepo = tracNghiemRepo;
        this.dapAnRepo = dapAnRepo;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (danhMucRepo.count() > 0) {
            return;
        }

        DanhMuc dm1 = new DanhMuc(1, "Thiết kế UI/UX Căn bản", "fa-palette");
        DanhMuc dm2 = new DanhMuc(2, "Phát triển Frontend Web", "fa-code");
        DanhMuc dm3 = new DanhMuc(3, "Cơ sở dữ liệu & SQL", "fa-database");
        DanhMuc dm4 = new DanhMuc(4, "Kiểm thử & Đảm bảo chất lượng", "fa-vial");
        danhMucRepo.saveAll(List.of(dm1, dm2, dm3, dm4));

        BaiHoc bh1 = new BaiHoc();
        bh1.setMaBH(101);
        bh1.setTenBH("Nguyên lý thị giác & Hệ thống lưới (Grid System) trong UI Design");
        bh1.setNoiDungBH("Thiết kế giao diện hiện đại đòi hỏi sự cân bằng giữa thẩm mỹ và tính khả dụng (Usability). Trong bài học này, chúng ta tìm hiểu về tỷ lệ vàng, khoảng trắng (Whitespace), phân cấp thị giác (Visual Hierarchy) và cách xây dựng lưới 12 cột chuẩn Responsive.\n\n1. Phân cấp thị giác: Sử dụng kích thước chữ, độ đậm nhạt và màu sắc tương phản để dẫn dắt ánh nhìn người dùng tới các nút hành động chính (CTA).\n2. Hệ thống lưới 12 cột: Giúp bố cục linh hoạt trên Desktop, Tablet và Mobile.\n3. Quy tắc 60-30-10 trong phối màu: 60% màu chủ đạo (nền), 30% màu bổ trợ (thẻ, khối), 10% màu nhấn (nút bấm, huy hiệu).");
        bh1.setLinkURL("https://www.youtube.com/embed/dQw4w9WgXcQ");
        bh1.setHinhAnh("https://images.unsplash.com/photo-1561070791-2526d30994b5?auto=format&fit=crop&w=900&q=80");
        bh1.setNgayDang(LocalDateTime.now().minusDays(2));
        bh1.setDanhMuc(dm1);

        BaiHoc bh2 = new BaiHoc();
        bh2.setMaBH(102);
        bh2.setTenBH("Xây dựng Layout hiện đại với CSS Flexbox & CSS Grid");
        bh2.setNoiDungBH("CSS Flexbox và CSS Grid là hai công cụ mạnh mẽ nhất để dàn trang web chuyên nghiệp mà không cần phụ thuộc vào các framework cồng kềnh.\n\n- Flexbox tối ưu cho bố cục một chiều (hàng ngang hoặc cột dọc), căn chỉnh tâm dễ dàng với justify-content và align-items.\n- CSS Grid lý tưởng cho bố cục hai chiều phức tạp với grid-template-columns và gap.");
        bh2.setLinkURL("https://developer.mozilla.org/en-US/docs/Web/CSS/CSS_grid_layout");
        bh2.setHinhAnh("https://images.unsplash.com/photo-1507721999472-8ed4421c4af2?auto=format&fit=crop&w=900&q=80");
        bh2.setNgayDang(LocalDateTime.now().minusDays(1));
        bh2.setDanhMuc(dm2);

        BaiHoc bh3 = new BaiHoc();
        bh3.setMaBH(103);
        bh3.setTenBH("Truy vấn SQL nâng cao & Tối ưu hóa Index trong SQL Server");
        bh3.setNoiDungBH("Làm chủ các câu lệnh SELECT, JOIN, GROUP BY và thiết kế khóa ngoại (Foreign Key) chuẩn hóa dữ liệu 3NF trong hệ quản trị cơ sở dữ liệu quan hệ.");
        bh3.setLinkURL("https://learn.microsoft.com/en-us/sql/");
        bh3.setHinhAnh("https://images.unsplash.com/photo-1544383835-bda2bc66a55d?auto=format&fit=crop&w=900&q=80");
        bh3.setNgayDang(LocalDateTime.now().minusHours(12));
        bh3.setDanhMuc(dm3);

        BaiHoc bh4 = new BaiHoc();
        bh4.setMaBH(104);
        bh4.setTenBH("Kiểm thử tích hợp (Integration Testing) với Spring Boot & MockMvc");
        bh4.setNoiDungBH("Hướng dẫn viết kịch bản kiểm thử tích hợp end-to-end cho tầng Controller, Filter bảo mật và Repository sử dụng H2 In-Memory Database.");
        bh4.setLinkURL("https://spring.io/guides/gs/testing-web/");
        bh4.setHinhAnh("https://images.unsplash.com/photo-1516116216624-53e697fedbea?auto=format&fit=crop&w=900&q=80");
        bh4.setNgayDang(LocalDateTime.now().minusHours(3));
        bh4.setDanhMuc(dm4);

        baiHocRepo.saveAll(List.of(bh1, bh2, bh3, bh4));

        InteractiveLab lab1 = new InteractiveLab();
        lab1.setMaTH(201);
        lab1.setTenThucHanh("Thực hành thiết lập biến CSS màu nhấn (Accent Color)");
        lab1.setMoTaThucHanh("Hoàn thiện đoạn mã CSS định nghĩa biến --primary-color có giá trị #4f46e5 để áp dụng cho nút bấm chính.");
        lab1.setTrangThaiBanDau(":root {\n  --primary-color: ___;\n}");
        lab1.setTrangThaiDung(":root {\n  --primary-color: #4f46e5;\n}");
        lab1.setGoiY("Thay thế dấu ___ bằng mã màu hex #4f46e5 (đừng quên dấu chấm phẩy ở cuối dòng).");
        lab1.setBaiHoc(bh1);

        InteractiveLab lab2 = new InteractiveLab();
        lab2.setMaTH(202);
        lab2.setTenThucHanh("Căn giữa phần tử bằng CSS Flexbox");
        lab2.setMoTaThucHanh("Viết thuộc tính CSS để bật chế độ Flexbox cho container: display: flex;");
        lab2.setTrangThaiBanDau(".container {\n  display: block;\n}");
        lab2.setTrangThaiDung(".container {\n  display: flex;\n}");
        lab2.setGoiY("Đổi giá trị của thuộc tính display từ block thành flex.");
        lab2.setBaiHoc(bh2);

        InteractiveLab lab3 = new InteractiveLab();
        lab3.setMaTH(203);
        lab3.setTenThucHanh("Truy vấn danh sách bài học từ bảng BAIHOC");
        lab3.setMoTaThucHanh("Viết câu lệnh SQL lấy tất cả cột từ bảng BAIHOC.");
        lab3.setTrangThaiBanDau("SELECT ___ FROM BAIHOC;");
        lab3.setTrangThaiDung("SELECT * FROM BAIHOC;");
        lab3.setGoiY("Sử dụng ký tự đại diện * để chọn toàn bộ các cột.");
        lab3.setBaiHoc(bh3);

        labRepo.saveAll(List.of(lab1, lab2, lab3));

        TaiNguyen tn1 = new TaiNguyen();
        tn1.setMaTaiNguyen(301);
        tn1.setTenTaiNguyen("Bộ UI Kit & Grid Template Figma chuẩn 12 cột");
        tn1.setLinkURL("https://www.figma.com/community");
        tn1.setDinhDang("FIG");
        tn1.setDungLuong("14.2 MB");
        tn1.setHinhAnhPreview("https://images.unsplash.com/photo-1586717791821-3f44a563fa4c?auto=format&fit=crop&w=400&q=80");
        tn1.setMoTa("File mẫu hệ thống lưới Responsive cho Desktop, Tablet và Mobile.");
        tn1.setBaiHoc(bh1);

        TaiNguyen tn2 = new TaiNguyen();
        tn2.setMaTaiNguyen(302);
        tn2.setTenTaiNguyen("CheatSheet CSS Flexbox & Grid Toàn Tập");
        tn2.setLinkURL("https://css-tricks.com/snippets/css/a-guide-to-flexbox/");
        tn2.setDinhDang("PDF");
        tn2.setDungLuong("2.8 MB");
        tn2.setHinhAnhPreview("https://images.unsplash.com/photo-1555066931-4365d14bab8c?auto=format&fit=crop&w=400&q=80");
        tn2.setMoTa("Tài liệu tra cứu nhanh các thuộc tính căn chỉnh Flexbox và Grid.");
        tn2.setBaiHoc(bh2);

        TaiNguyen tn3 = new TaiNguyen();
        tn3.setMaTaiNguyen(303);
        tn3.setTenTaiNguyen("Script khởi tạo CSDL SQLUIUX.sql");
        tn3.setLinkURL("#");
        tn3.setDinhDang("SQL");
        tn3.setDungLuong("4.5 KB");
        tn3.setMoTa("Tập lệnh tạo 6 bảng dữ liệu chuẩn QLHV trên SQL Server.");
        tn3.setBaiHoc(bh3);

        taiNguyenRepo.saveAll(List.of(tn1, tn2, tn3));

        TracNghiem q1 = new TracNghiem();
        q1.setMaTN(401);
        q1.setNoiDungCauHoi("Trong quy tắc phối màu UI 60-30-10, tỷ lệ 10% thường được dùng cho thành phần nào?");
        q1.setLoiGiaiThich("10% là màu nhấn (Accent Color), dùng cho các nút hành động chính (CTA), biểu tượng quan trọng hoặc trạng thái nổi bật để thu hút sự chú ý.");
        q1.setBaiHoc(bh1);
        tracNghiemRepo.save(q1);

        DapAn da1 = new DapAn();
        da1.setMaDA(501);
        da1.setNoiDungDapAn("Màu nền tổng thể của toàn bộ trang web");
        da1.setIsCorrect(false);
        da1.setTracNghiem(q1);

        DapAn da2 = new DapAn();
        da2.setMaDA(502);
        da2.setNoiDungDapAn("Màu nhấn (Accent Color) cho nút bấm CTA và điểm nhấn tương tác");
        da2.setIsCorrect(true);
        da2.setTracNghiem(q1);

        DapAn da3 = new DapAn();
        da3.setMaDA(503);
        da3.setNoiDungDapAn("Màu đường viền mờ của bảng dữ liệu");
        da3.setIsCorrect(false);
        da3.setTracNghiem(q1);

        TracNghiem q2 = new TracNghiem();
        q2.setMaTN(402);
        q2.setNoiDungCauHoi("Thuộc tính nào trong CSS Flexbox dùng để căn chỉnh các phần tử con theo trục chính (Main Axis)?");
        q2.setLoiGiaiThich("justify-content điều khiển sự phân bố khoảng cách và căn chỉnh dọc theo trục chính (Main Axis), trong khi align-items căn chỉnh theo trục phụ (Cross Axis).");
        q2.setBaiHoc(bh2);
        tracNghiemRepo.save(q2);

        DapAn da4 = new DapAn();
        da4.setMaDA(504);
        da4.setNoiDungDapAn("justify-content");
        da4.setIsCorrect(true);
        da4.setTracNghiem(q2);

        DapAn da5 = new DapAn();
        da5.setMaDA(505);
        da5.setNoiDungDapAn("align-content");
        da5.setIsCorrect(false);
        da5.setTracNghiem(q2);

        dapAnRepo.saveAll(List.of(da1, da2, da3, da4, da5));
    }
}
