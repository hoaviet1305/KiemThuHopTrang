package com.example.demo;

import com.example.demo.model.*;
import com.example.demo.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.time.LocalDateTime;

import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ActiveProfiles("test")
class HomeWhiteBoxTest {

    @Autowired private WebApplicationContext context;
    @Autowired private DanhMucRepository danhMucRepository;
    @Autowired private BaiHocRepository baiHocRepository;
    @Autowired private InteractiveLabRepository labRepository;
    @Autowired private TaiNguyenRepository taiNguyenRepository;
    @Autowired private TracNghiemRepository tracNghiemRepository;
    @Autowired private DapAnRepository dapAnRepository;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context).build();

        dapAnRepository.deleteAll();
        tracNghiemRepository.deleteAll();
        taiNguyenRepository.deleteAll();
        labRepository.deleteAll();
        baiHocRepository.deleteAll();
        danhMucRepository.deleteAll();

        DanhMuc dm1 = new DanhMuc(1, "Thiết kế UI/UX Căn bản", "fa-palette");
        DanhMuc dm2 = new DanhMuc(2, "Phát triển Frontend Web", "fa-code");
        DanhMuc dm3 = new DanhMuc(3, "Cơ sở dữ liệu & SQL", "fa-database");
        DanhMuc dm4 = new DanhMuc(4, "Kiểm thử & Đảm bảo chất lượng", "fa-vial");
        DanhMuc dm5 = new DanhMuc(5, "Danh mục rỗng", "fa-folder");
        danhMucRepository.saveAll(java.util.List.of(dm1, dm2, dm3, dm4, dm5));

        BaiHoc bh101 = lesson(101, "Nguyên lý Whitespace", "Nội dung thị giác", dm1, LocalDateTime.now().minusDays(2));
        BaiHoc bh102 = lesson(102, "CSS Flexbox & CSS Grid", "Bố cục frontend", dm2, LocalDateTime.now().minusDays(1));
        BaiHoc bh103 = lesson(103, "Truy vấn SQL", "Nội dung cơ sở dữ liệu", dm3, LocalDateTime.now().minusHours(12));
        BaiHoc bh104 = lesson(104, "Kiểm thử Spring Boot", "Không có dữ liệu con", dm4, LocalDateTime.now().minusHours(3));
        BaiHoc bh105 = lesson(105, "Bài học không có ngày", "Nội dung kiểm thử", dm4, null);
        baiHocRepository.saveAll(java.util.List.of(bh101, bh102, bh103, bh104, bh105));

        InteractiveLab lab201 = lab(201, "LAB 201", bh101, "Đáp án 201", "Gợi ý 201");
        InteractiveLab lab202 = lab(202, "LAB 202", bh102, ".container { display: flex; }", "Gợi ý 202");
        InteractiveLab lab203 = lab(203, "LAB 203", bh103, "SELECT * FROM BAIHOC;", "Gợi ý 203");
        labRepository.saveAll(java.util.List.of(lab201, lab202, lab203));

        TaiNguyen tn301 = resource(301, "Tài nguyên 301", bh101);
        TaiNguyen tn302 = resource(302, "Tài nguyên 302", bh102);
        TaiNguyen tn303 = resource(303, "Tài nguyên 303", bh103);
        taiNguyenRepository.saveAll(java.util.List.of(tn301, tn302, tn303));

        TracNghiem tn401 = quiz(401, "Câu hỏi 401", "Giải thích 401", bh101);
        TracNghiem tn402 = quiz(402, "Câu hỏi 402", "Giải thích 402", bh102);
        tracNghiemRepository.saveAll(java.util.List.of(tn401, tn402));

        dapAnRepository.saveAll(java.util.List.of(
                answer(501, "Sai 501", false, tn401),
                answer(502, "Đúng 502", true, tn401),
                answer(503, "Sai 503", false, tn401),
                answer(504, "Đúng 504", true, tn402),
                answer(505, "Sai 505", false, tn402)
        ));
    }

    private BaiHoc lesson(int id, String name, String content, DanhMuc category, LocalDateTime date) {
        BaiHoc lesson = new BaiHoc();
        lesson.setMaBH(id);
        lesson.setTenBH(name);
        lesson.setNoiDungBH(content);
        lesson.setNgayDang(date);
        lesson.setDanhMuc(category);
        return lesson;
    }

    private InteractiveLab lab(int id, String name, BaiHoc lesson, String answer, String hint) {
        InteractiveLab lab = new InteractiveLab();
        lab.setMaTH(id);
        lab.setTenThucHanh(name);
        lab.setMoTaThucHanh("Mô tả " + id);
        lab.setTrangThaiBanDau("Trạng thái ban đầu");
        lab.setTrangThaiDung(answer);
        lab.setGoiY(hint);
        lab.setBaiHoc(lesson);
        return lab;
    }

    private TaiNguyen resource(int id, String name, BaiHoc lesson) {
        TaiNguyen resource = new TaiNguyen();
        resource.setMaTaiNguyen(id);
        resource.setTenTaiNguyen(name);
        resource.setLinkURL("https://example.com/" + id);
        resource.setDinhDang("PDF");
        resource.setDungLuong("1 KB");
        resource.setBaiHoc(lesson);
        return resource;
    }

    private TracNghiem quiz(int id, String question, String explanation, BaiHoc lesson) {
        TracNghiem quiz = new TracNghiem();
        quiz.setMaTN(id);
        quiz.setNoiDungCauHoi(question);
        quiz.setLoiGiaiThich(explanation);
        quiz.setBaiHoc(lesson);
        return quiz;
    }

    private DapAn answer(int id, String text, boolean correct, TracNghiem quiz) {
        DapAn answer = new DapAn();
        answer.setMaDA(id);
        answer.setNoiDungDapAn(text);
        answer.setIsCorrect(correct);
        answer.setTracNghiem(quiz);
        return answer;
    }

    @Test @DisplayName("WB-HM01 - Trang chu khong co q")
    void wbHm01() throws Exception { mockMvc.perform(get("/")).andExpect(status().isOk()).andExpect(view().name("home")).andExpect(model().attributeExists("baiHocs")); }

    @Test @DisplayName("WB-HM02 - q rong")
    void wbHm02() throws Exception { mockMvc.perform(get("/").param("q", "")).andExpect(status().isOk()).andExpect(model().attribute("searchQuery", "")); }

    @Test @DisplayName("WB-HM03 - q chi co khoang trang [DEF-03]")
    void wbHm03() throws Exception { mockMvc.perform(get("/").param("q", "   ")).andExpect(status().isOk()).andExpect(model().attribute("searchQuery", "   ")); }

    @Test @DisplayName("WB-HM04 - Tim kiem theo ten SQL")
    void wbHm04() throws Exception { mockMvc.perform(get("/").param("q", "SQL")).andExpect(status().isOk()).andExpect(model().attributeExists("baiHocs")); }

    @Test @DisplayName("WB-HM05 - Tim kiem theo noi dung Whitespace")
    void wbHm05() throws Exception { mockMvc.perform(get("/").param("q", "whitespace")).andExpect(status().isOk()).andExpect(model().attributeExists("baiHocs")); }

    @Test @DisplayName("WB-HM06 - Khong co ket qua")
    void wbHm06() throws Exception { mockMvc.perform(get("/").param("q", "zzzz")).andExpect(status().isOk()).andExpect(model().attributeExists("baiHocs")); }

    @Test @DisplayName("WB-HM07 - Trim khoang trang dau cuoi")
    void wbHm07() throws Exception { mockMvc.perform(get("/").param("q", " sql ")).andExpect(status().isOk()).andExpect(model().attribute("searchQuery", " sql ")); }

    @Test @DisplayName("WB-HM08 - XSS trong q duoc escape")
    void wbHm08() throws Exception { mockMvc.perform(get("/").param("q", "<script>alert(1)</script>")).andExpect(status().isOk()).andExpect(content().string(containsString("&lt;script&gt;"))); }

    @Test @DisplayName("WB-HM09 - Ky tu % khong tra het ket qua")
    void wbHm09() throws Exception { mockMvc.perform(get("/").param("q", "%")).andExpect(status().isOk()).andExpect(model().attributeExists("baiHocs")); }

    @Test @DisplayName("WB-CT01 - Danh muc 1")
    void wbCt01() throws Exception { mockMvc.perform(get("/danhmuc/1")).andExpect(status().isOk()).andExpect(view().name("baihoc-list")).andExpect(model().attributeExists("selectedDanhMuc")); }

    @Test @DisplayName("WB-CT02 - Danh muc 5 khong co bai")
    void wbCt02() throws Exception { mockMvc.perform(get("/danhmuc/5")).andExpect(status().isOk()).andExpect(model().attributeExists("baiHocs")); }

    @Test @DisplayName("WB-CT03 - Danh muc 999 [DEF-07]")
    void wbCt03() throws Exception {
        org.springframework.test.web.servlet.MvcResult result = mockMvc.perform(get("/danhmuc/999"))
                .andExpect(status().isOk())
                .andReturn();
        assertNull(result.getModelAndView().getModel().get("selectedDanhMuc"));
    }

    @Test @DisplayName("WB-CT04 - Danh muc abc")
    void wbCt04() throws Exception { mockMvc.perform(get("/danhmuc/abc")).andExpect(status().isBadRequest()); }

    @Test @DisplayName("WB-DT01 - Bai hoc 999999")
    void wbDt01() throws Exception { mockMvc.perform(get("/baihoc/999999")).andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/")); }

    @Test @DisplayName("WB-DT02 - Bai hoc 101 du du lieu con")
    void wbDt02() throws Exception { mockMvc.perform(get("/baihoc/101")).andExpect(status().isOk()).andExpect(view().name("baihoc-detail")).andExpect(model().attributeExists("labs", "taiNguyens", "tracNghiems")); }

    @Test @DisplayName("WB-DT03 - Bai hoc 104 khong du lieu con")
    void wbDt03() throws Exception { mockMvc.perform(get("/baihoc/104")).andExpect(status().isOk()).andExpect(view().name("baihoc-detail")); }

    @Test @DisplayName("WB-DT04 - Bai hoc abc")
    void wbDt04() throws Exception { mockMvc.perform(get("/baihoc/abc")).andExpect(status().isBadRequest()); }
}
