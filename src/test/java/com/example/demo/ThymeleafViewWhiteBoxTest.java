package com.example.demo;

import com.example.demo.model.BaiHoc;
import com.example.demo.model.DanhMuc;
import com.example.demo.model.InteractiveLab;
import com.example.demo.model.TaiNguyen;
import com.example.demo.repository.BaiHocRepository;
import com.example.demo.repository.DanhMucRepository;
import com.example.demo.repository.InteractiveLabRepository;
import com.example.demo.repository.TaiNguyenRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.time.LocalDateTime;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ActiveProfiles("test")
class ThymeleafViewWhiteBoxTest {

    @Autowired private WebApplicationContext context;
    @Autowired private DanhMucRepository danhMucRepository;
    @Autowired private BaiHocRepository baiHocRepository;
    @Autowired private InteractiveLabRepository labRepository;
    @Autowired private TaiNguyenRepository taiNguyenRepository;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
        labRepository.deleteAll();
        taiNguyenRepository.deleteAll();
        baiHocRepository.deleteAll();
        danhMucRepository.deleteAll();

        DanhMuc category = new DanhMuc(1, "UI/UX", "fa-palette");
        danhMucRepository.save(category);

        BaiHoc lesson101 = new BaiHoc();
        lesson101.setMaBH(101);
        lesson101.setTenBH("<b>x</b> & Bài học");
        lesson101.setNoiDungBH("Nội dung <b>x</b>");
        lesson101.setHinhAnh("https://example.com/image.jpg");
        lesson101.setLinkURL("https://example.com/reference");
        lesson101.setNgayDang(LocalDateTime.now());
        lesson101.setDanhMuc(category);
        baiHocRepository.save(lesson101);

        BaiHoc lesson102 = new BaiHoc();
        lesson102.setMaBH(102);
        lesson102.setTenBH("Bài không có media");
        lesson102.setNoiDungBH("Nội dung");
        lesson102.setHinhAnh("");
        lesson102.setLinkURL("");
        lesson102.setNgayDang(null);
        lesson102.setDanhMuc(null);
        baiHocRepository.save(lesson102);

        InteractiveLab lab = new InteractiveLab();
        lab.setMaTH(201);
        lab.setTenThucHanh("Lab 201");
        lab.setMoTaThucHanh("Mô tả lab");
        lab.setTrangThaiBanDau("Trạng thái ban đầu");
        lab.setTrangThaiDung("Đáp án đúng");
        lab.setGoiY("Gợi ý");
        lab.setBaiHoc(lesson101);
        labRepository.save(lab);

        TaiNguyen resource = new TaiNguyen();
        resource.setMaTaiNguyen(301);
        resource.setTenTaiNguyen("Tai nguyen 301");
        resource.setLinkURL("https://example.com/file.pdf");
        resource.setDinhDang("PDF");
        resource.setDungLuong("1 KB");
        resource.setMoTa("Mô tả tài nguyên");
        resource.setBaiHoc(lesson101);
        taiNguyenRepository.save(resource);
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
            "WB-VW01",
            "WB-VW02",
            "WB-VW03",
            "WB-VW04",
            "WB-VW05",
            "WB-VW06",
            "WB-VW07",
            "WB-VW08"
    })
    void wbViewCases(String code) throws Exception {
        switch (code) {
            case "WB-VW01" -> mockMvc.perform(get("/baihoc/102"))
                    .andExpect(status().isOk())
                    .andExpect(content().string(not(containsString("<img"))));
            case "WB-VW02" -> mockMvc.perform(get("/baihoc/102"))
                    .andExpect(status().isOk())
                    .andExpect(content().string(not(containsString("<img"))));
            case "WB-VW03" -> mockMvc.perform(get("/baihoc/101"))
                    .andExpect(status().isOk())
                    .andExpect(content().string(containsString("https://example.com/image.jpg")));
            case "WB-VW04" -> mockMvc.perform(get("/baihoc/102"))
                    .andExpect(status().isOk())
                    .andExpect(content().string(not(containsString("Tài liệu / Video tham khảo"))));
            case "WB-VW05" -> mockMvc.perform(get("/baihoc/102"))
                    .andExpect(status().isOk())
                    .andExpect(content().string(not(containsString("fa-calendar"))));
            case "WB-VW06" -> mockMvc.perform(get("/baihoc/102"))
                    .andExpect(status().isOk())
                    .andExpect(content().string(not(containsString("Xem thêm bài cùng danh mục"))));
            case "WB-VW07" -> mockMvc.perform(get("/baihoc/101"))
                    .andExpect(status().isOk())
                    .andExpect(content().string(containsString("Phòng thí nghiệm tương tác")))
                    .andExpect(content().string(containsString("Tai nguyen 301")));
            case "WB-VW08" -> mockMvc.perform(get("/baihoc/101"))
                    .andExpect(status().isOk())
                    .andExpect(content().string(containsString("&lt;b&gt;x&lt;/b&gt;")));
        }
    }
}
