package com.example.demo;

import com.example.demo.config.AdminAuthFilter;
import com.example.demo.model.*;
import com.example.demo.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ActiveProfiles("test")
class AdminCrudWhiteBoxTest {

    @Autowired private WebApplicationContext context;
    @Autowired private AdminAuthFilter authFilter;
    @Autowired private DanhMucRepository danhMucRepository;
    @Autowired private BaiHocRepository baiHocRepository;
    @Autowired private InteractiveLabRepository labRepository;
    @Autowired private TaiNguyenRepository taiNguyenRepository;
    @Autowired private TracNghiemRepository tracNghiemRepository;
    @Autowired private DapAnRepository dapAnRepository;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context).addFilters(authFilter).build();
        dapAnRepository.deleteAll();
        tracNghiemRepository.deleteAll();
        taiNguyenRepository.deleteAll();
        labRepository.deleteAll();
        baiHocRepository.deleteAll();
        danhMucRepository.deleteAll();

        DanhMuc dm1 = new DanhMuc(1, "UI/UX", "fa-palette");
        DanhMuc dm2 = new DanhMuc(2, "Frontend", "fa-code");
        DanhMuc dm3 = new DanhMuc(3, "SQL", "fa-database");
        DanhMuc dm4 = new DanhMuc(4, "Testing", "fa-vial");
        danhMucRepository.saveAll(java.util.List.of(dm1, dm2, dm3, dm4));

        BaiHoc bh101 = lesson(101, "Bài 101", dm1, LocalDateTime.now().minusDays(2));
        BaiHoc bh102 = lesson(102, "Bài 102", dm2, LocalDateTime.now().minusDays(1));
        BaiHoc bh103 = lesson(103, "Bài 103", dm3, LocalDateTime.now().minusHours(12));
        BaiHoc bh104 = lesson(104, "Bài 104", dm4, LocalDateTime.now().minusHours(3));
        baiHocRepository.saveAll(java.util.List.of(bh101, bh102, bh103, bh104));

        labRepository.saveAll(java.util.List.of(
                lab(201, bh101, "SELECT 201;"),
                lab(202, bh102, ".container { display: flex; }"),
                lab(203, bh103, "SELECT * FROM BAIHOC;")
        ));

        TaiNguyen tn1 = resource(301, bh101);
        taiNguyenRepository.save(tn1);

        TracNghiem quiz = quiz(401, bh101);
        tracNghiemRepository.save(quiz);
        dapAnRepository.saveAll(java.util.List.of(answer(501, false, quiz), answer(502, true, quiz), answer(503, false, quiz)));
    }

    private MockHttpSession adminSession() {
        MockHttpSession session = new MockHttpSession();
        session.setAttribute(AdminAuthFilter.ADMIN_SESSION_KEY, true);
        session.setAttribute("ADMIN_USER", "admin");
        return session;
    }

    private BaiHoc lesson(int id, String name, DanhMuc category, LocalDateTime date) {
        BaiHoc lesson = new BaiHoc();
        lesson.setMaBH(id);
        lesson.setTenBH(name);
        lesson.setNoiDungBH("Nội dung " + id);
        lesson.setNgayDang(date);
        lesson.setDanhMuc(category);
        return lesson;
    }

    private InteractiveLab lab(int id, BaiHoc lesson, String expected) {
        InteractiveLab lab = new InteractiveLab();
        lab.setMaTH(id);
        lab.setTenThucHanh("Lab " + id);
        lab.setMoTaThucHanh("Mô tả " + id);
        lab.setTrangThaiBanDau("Trạng thái ban đầu");
        lab.setTrangThaiDung(expected);
        lab.setGoiY("Gợi ý " + id);
        lab.setBaiHoc(lesson);
        return lab;
    }

    private TaiNguyen resource(int id, BaiHoc lesson) {
        TaiNguyen resource = new TaiNguyen();
        resource.setMaTaiNguyen(id);
        resource.setTenTaiNguyen("Tài nguyên " + id);
        resource.setLinkURL("https://example.com/" + id);
        resource.setDinhDang("PDF");
        resource.setDungLuong("1 KB");
        resource.setMoTa("Mô tả " + id);
        resource.setBaiHoc(lesson);
        return resource;
    }

    private TracNghiem quiz(int id, BaiHoc lesson) {
        TracNghiem quiz = new TracNghiem();
        quiz.setMaTN(id);
        quiz.setNoiDungCauHoi("Câu hỏi " + id);
        quiz.setLoiGiaiThich("Giải thích " + id);
        quiz.setBaiHoc(lesson);
        return quiz;
    }

    private DapAn answer(int id, boolean correct, TracNghiem quiz) {
        DapAn answer = new DapAn();
        answer.setMaDA(id);
        answer.setNoiDungDapAn("Đáp án " + id);
        answer.setIsCorrect(correct);
        answer.setTracNghiem(quiz);
        return answer;
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
            "WB-LO01", "WB-LO02", "WB-AD01", "WB-AD02",
            "WB-DM01", "WB-DM02", "WB-DM03", "WB-DM04", "WB-DM05", "WB-DM06",
            "WB-DM07", "WB-DM08", "WB-DM09", "WB-DM10", "WB-DM11",
            "WB-BH01", "WB-BH02", "WB-BH03", "WB-BH04", "WB-BH05", "WB-BH06",
            "WB-BH07", "WB-BH08", "WB-BH09",
            "WB-LB01", "WB-LB02", "WB-LB03", "WB-LB04", "WB-LB05", "WB-LB06",
            "WB-LB07", "WB-LB08", "WB-LB09"
    })
    void wbCrudCases(String code) throws Exception {
        MockHttpSession session = adminSession();

        switch (code) {
            case "WB-LO01" -> {
                MvcResult result = mockMvc.perform(get("/logout").session(session)).andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/login")).andReturn();
                assertTrue(result.getRequest().getSession(false) == null || !result.getRequest().getSession(false).getId().equals(session.getId()));
            }
            case "WB-LO02" -> {
                mockMvc.perform(get("/logout").session(session)).andExpect(status().is3xxRedirection());
                mockMvc.perform(get("/admin").session(session)).andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/login"));
            }
            case "WB-AD01", "WB-AD02" -> {
                if (code.equals("WB-AD01")) {
                    dapAnRepository.deleteAll(); tracNghiemRepository.deleteAll(); taiNguyenRepository.deleteAll(); labRepository.deleteAll(); baiHocRepository.deleteAll(); danhMucRepository.deleteAll();
                }
                mockMvc.perform(get("/admin").session(session)).andExpect(status().isOk()).andExpect(view().name("admin/index"));
            }
            case "WB-DM01" -> {
                mockMvc.perform(post("/admin/danhmuc/save").session(session).param("maDM","5").param("tenDanhMuc","Bảo mật").param("iconURL","fa-lock")).andExpect(status().is3xxRedirection());
                assertTrue(danhMucRepository.findById(5).isPresent());
            }
            case "WB-DM02" -> {
                mockMvc.perform(post("/admin/danhmuc/save").session(session).param("maDM","1").param("tenDanhMuc","UI/UX nâng cao").param("iconURL","fa-palette")).andExpect(status().is3xxRedirection());
                assertEquals("UI/UX nâng cao", danhMucRepository.findById(1).orElseThrow().getTenDanhMuc());
            }
            case "WB-DM03" -> {
                mockMvc.perform(post("/admin/danhmuc/save").session(session).param("maDM","6").param("tenDanhMuc","Mạng")).andExpect(status().is3xxRedirection());
                assertEquals("fa-folder", danhMucRepository.findById(6).orElseThrow().getIconURL());
            }
            case "WB-DM04" -> {
                mockMvc.perform(post("/admin/danhmuc/save").session(session).param("maDM","7").param("tenDanhMuc", "").param("iconURL","fa-folder")).andExpect(status().is3xxRedirection());
                assertTrue(danhMucRepository.findById(7).isPresent());
            }
            case "WB-DM05" -> {
                mockMvc.perform(post("/admin/danhmuc/save").session(session).param("maDM","8").param("iconURL","fa-folder")).andExpect(status().isBadRequest());
            }
            case "WB-DM06" -> mockMvc.perform(post("/admin/danhmuc/save").session(session).param("maDM","abc").param("tenDanhMuc","Sai kiểu")).andExpect(status().isBadRequest());
            case "WB-DM07" -> {
                mockMvc.perform(post("/admin/danhmuc/save").session(session).param("maDM","1").param("tenDanhMuc","UI/UX nâng cao").param("iconURL","fa-folder")).andExpect(status().is3xxRedirection());
                assertEquals("fa-folder", danhMucRepository.findById(1).orElseThrow().getIconURL());
            }
            case "WB-DM08" -> {
                mockMvc.perform(post("/admin/danhmuc/delete/5").session(session)).andExpect(status().is3xxRedirection());
            }
            case "WB-DM09" -> {
                mockMvc.perform(post("/admin/danhmuc/delete/1").session(session)).andExpect(status().is3xxRedirection());
                assertFalse(danhMucRepository.findById(1).isPresent());
            }
            case "WB-DM10" -> mockMvc.perform(post("/admin/danhmuc/delete/999").session(session)).andExpect(status().is3xxRedirection());
            case "WB-DM11" -> mockMvc.perform(post("/admin/danhmuc/delete/abc").session(session)).andExpect(status().isBadRequest());

            case "WB-BH01" -> {
                mockMvc.perform(post("/admin/baihoc/save").session(session).param("maBH","201").param("tenBH","Bài mới").param("noiDungBH","ND").param("maDM","1")).andExpect(status().is3xxRedirection());
                assertTrue(baiHocRepository.findById(201).isPresent());
            }
            case "WB-BH02" -> {
                BaiHoc before = baiHocRepository.findById(101).orElseThrow();
                LocalDateTime date = before.getNgayDang();
                mockMvc.perform(post("/admin/baihoc/save").session(session).param("maBH","101").param("tenBH","Tên mới").param("noiDungBH","ND mới").param("maDM","2")).andExpect(status().is3xxRedirection());
                BaiHoc after = baiHocRepository.findById(101).orElseThrow();
                assertEquals(date, after.getNgayDang());
            }
            case "WB-BH03" -> {
                mockMvc.perform(post("/admin/baihoc/save").session(session).param("maBH","202").param("tenBH","Mồ côi").param("noiDungBH","ND").param("maDM","999")).andExpect(status().is3xxRedirection());
                assertTrue(baiHocRepository.findById(202).isPresent());
                assertNull(baiHocRepository.findById(202).orElseThrow().getDanhMuc());
            }
            case "WB-BH04" -> {
                mockMvc.perform(post("/admin/baihoc/save").session(session).param("maBH","101").param("tenBH","Tên mới").param("noiDungBH","ND mới").param("maDM","999")).andExpect(status().is3xxRedirection());
                assertEquals(1, baiHocRepository.findById(101).orElseThrow().getDanhMuc().getMaDM());
            }
            case "WB-BH05" -> {
                mockMvc.perform(post("/admin/baihoc/save").session(session).param("maBH","101").param("tenBH","Tên mới").param("noiDungBH","ND mới").param("maDM","1")).andExpect(status().is3xxRedirection());
                BaiHoc lesson = baiHocRepository.findById(101).orElseThrow();
                assertNull(lesson.getLinkURL());
                assertNull(lesson.getHinhAnh());
            }
            case "WB-BH06" -> mockMvc.perform(post("/admin/baihoc/save").session(session).param("maBH","106").param("tenBH","Thiếu ND").param("maDM","1")).andExpect(status().isBadRequest());
            case "WB-BH07" -> {
                BaiHoc lesson105 = lesson(105, "Ngày null", danhMucRepository.findById(4).orElseThrow(), null);
                baiHocRepository.save(lesson105);
                mockMvc.perform(post("/admin/baihoc/save").session(session).param("maBH","105").param("tenBH","Tên cập nhật").param("noiDungBH","ND").param("maDM","4")).andExpect(status().is3xxRedirection());
                assertNotNull(baiHocRepository.findById(105).orElseThrow().getNgayDang());
            }
            case "WB-BH08" -> {
                mockMvc.perform(post("/admin/baihoc/delete/101").session(session)).andExpect(status().is3xxRedirection());
                assertFalse(baiHocRepository.findById(101).isPresent());
            }
            case "WB-BH09" -> mockMvc.perform(post("/admin/baihoc/delete/999999").session(session)).andExpect(status().is3xxRedirection());

            case "WB-LB01" -> {
                mockMvc.perform(post("/admin/lab/save").session(session).param("maTH","204").param("tenThucHanh","Lab mới").param("moTaThucHanh","Mô tả").param("trangThaiBanDau","Ban đầu").param("trangThaiDung","Kết quả").param("maBH","101")).andExpect(status().is3xxRedirection());
                assertEquals(101, labRepository.findById(204).orElseThrow().getBaiHoc().getMaBH());
            }
            case "WB-LB02" -> {
                mockMvc.perform(post("/admin/lab/save").session(session).param("maTH","205").param("tenThucHanh","Lab mồ côi").param("moTaThucHanh","Mô tả").param("trangThaiBanDau","Ban đầu").param("trangThaiDung","Kết quả").param("maBH","999")).andExpect(status().is3xxRedirection());
                assertNull(labRepository.findById(205).orElseThrow().getBaiHoc());
            }
            case "WB-LB03" -> {
                mockMvc.perform(post("/admin/lab/save").session(session).param("maTH","201").param("tenThucHanh","Lab cập nhật").param("moTaThucHanh","Mô tả").param("trangThaiBanDau","Ban đầu mới").param("trangThaiDung","color: red;").param("maBH","101")).andExpect(status().is3xxRedirection());
                assertEquals("color: red;", labRepository.findById(201).orElseThrow().getTrangThaiDung());
            }
            case "WB-LB04" -> {
                mockMvc.perform(post("/admin/lab/save").session(session).param("maTH","206").param("tenThucHanh","Lab gợi ý null").param("moTaThucHanh","Mô tả").param("trangThaiBanDau","Ban đầu").param("trangThaiDung","Kết quả").param("maBH","101")).andExpect(status().is3xxRedirection());
                assertNull(labRepository.findById(206).orElseThrow().getGoiY());
            }
            case "WB-LB05" -> mockMvc.perform(post("/admin/lab/save").session(session).param("maTH","207").param("tenThucHanh","Thiếu đáp án").param("moTaThucHanh","Mô tả").param("trangThaiBanDau","Ban đầu").param("maBH","101")).andExpect(status().isBadRequest());
            case "WB-LB06" -> {
                mockMvc.perform(post("/admin/lab/save").session(session).param("maTH","201").param("tenThucHanh","Lab cập nhật").param("moTaThucHanh","Mô tả").param("trangThaiBanDau","Ban đầu").param("trangThaiDung","Kết quả").param("maBH","999")).andExpect(status().is3xxRedirection());
                assertEquals(101, labRepository.findById(201).orElseThrow().getBaiHoc().getMaBH());
            }
            case "WB-LB07" -> {
                mockMvc.perform(post("/admin/lab/save").session(session).param("maTH","201").param("tenThucHanh","Lab cập nhật").param("moTaThucHanh","Mô tả").param("trangThaiBanDau","Ban đầu mới").param("trangThaiDung","Kết quả").param("maBH","101")).andExpect(status().is3xxRedirection());
                mockMvc.perform(get("/baihoc/101").session(session)).andExpect(status().isOk()).andExpect(content().string(org.hamcrest.Matchers.containsString("Ban đầu mới")));
            }
            case "WB-LB08" -> mockMvc.perform(post("/admin/lab/delete/203").session(session)).andExpect(status().is3xxRedirection());
            case "WB-LB09" -> mockMvc.perform(post("/admin/lab/delete/999").session(session)).andExpect(status().is3xxRedirection());
        }
    }
}
