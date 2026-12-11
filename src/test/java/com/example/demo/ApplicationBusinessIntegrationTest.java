package com.example.demo;

import com.example.demo.config.AdminAuthFilter;
import com.example.demo.model.DapAn;
import com.example.demo.model.InteractiveLab;
import com.example.demo.repository.DapAnRepository;
import com.example.demo.repository.InteractiveLabRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ActiveProfiles("test")
class ApplicationBusinessIntegrationTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private AdminAuthFilter adminAuthFilter;

    @Autowired
    private DapAnRepository dapAnRepo;

    @Autowired
    private InteractiveLabRepository labRepo;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext)
                .addFilters(adminAuthFilter)
                .build();

        DapAn wrongAnswer = new DapAn();
        wrongAnswer.setMaDA(501);
        wrongAnswer.setNoiDungDapAn("Sai");
        wrongAnswer.setIsCorrect(false);
        dapAnRepo.save(wrongAnswer);

        DapAn correctAnswer = new DapAn();
        correctAnswer.setMaDA(502);
        correctAnswer.setNoiDungDapAn("Đúng");
        correctAnswer.setIsCorrect(true);
        dapAnRepo.save(correctAnswer);

        InteractiveLab lab = new InteractiveLab();
        lab.setMaTH(202);
        lab.setTrangThaiDung(".container { display: flex; }");
        lab.setGoiY("Đổi display thành flex.");
        labRepo.save(lab);
    }

    @Test
    void it00_contextLoads() {
    }

    @Test
    void it01_homePageReturns200AndHomeView() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("home"));
    }

    @Test
    void it02_adminWithoutSessionRedirectsToLogin() throws Exception {
        mockMvc.perform(get("/admin"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));
    }

    @Test
    void it03_adminLoginAndAccessDashboard() throws Exception {
        MvcResult loginResult = mockMvc.perform(post("/login")
                        .param("username", "admin")
                        .param("password", "admin123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin"))
                .andReturn();

        MockHttpSession session = (MockHttpSession) loginResult.getRequest().getSession(false);

        mockMvc.perform(get("/admin").session(session))
                .andExpect(status().isOk())
                .andExpect(view().name("admin/index"));
    }

    @Test
    void it04_baiHocListByDanhMuc() throws Exception {
        mockMvc.perform(get("/danhmuc/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("baihoc-list"));
    }

    @Test
    void it05_nonExistentBaiHocRedirectsHome() throws Exception {
        mockMvc.perform(get("/baihoc/999999"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));
    }

    @Test
    void it06_apiQuizCheckNotFoundReturnsOkFalse() throws Exception {
        mockMvc.perform(post("/api/quiz/check")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"maDA\": 999999}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ok").value(false));
    }

    @Test
    void it07_apiLabCheckNotFoundReturnsOkFalse() throws Exception {
        mockMvc.perform(post("/api/lab/check")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"maTH\": 999999, \"answer\": \"test\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ok").value(false));
    }

    @Test
    void it08_loginFailureReturnsLoginViewWithError() throws Exception {
        mockMvc.perform(post("/login")
                        .param("username", "wrong")
                        .param("password", "wrong"))
                .andExpect(status().isOk())
                .andExpect(view().name("login"))
                .andExpect(model().attributeExists("error"));
    }

    @Test
    void it09_quizMissingAndMalformedMaDA() throws Exception {
        mockMvc.perform(post("/api/quiz/check")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ok").value(false))
                .andExpect(jsonPath("$.message").value("Thiếu mã đáp án (maDA)"));

        mockMvc.perform(post("/api/quiz/check")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"maDA\": \"abc\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ok").value(false))
                .andExpect(jsonPath("$.message").value("Mã đáp án không hợp lệ"));
    }

    @Test
    void it10_quizReturnsCorrectAndIncorrectBranch() throws Exception {
        mockMvc.perform(post("/api/quiz/check")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"maDA\": 501}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.correct").value(false));

        mockMvc.perform(post("/api/quiz/check")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"maDA\": 502}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.correct").value(true));
    }

    @Test
    void it11_labMissingMalformedCorrectAndIncorrectBranch() throws Exception {
        mockMvc.perform(post("/api/lab/check")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Thiếu mã thực hành (maTH)"));

        mockMvc.perform(post("/api/lab/check")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"maTH\": \"abc\", \"answer\": \"test\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Mã thực hành không hợp lệ"));

        mockMvc.perform(post("/api/lab/check")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"maTH\": 202, \"answer\": \".container { display: flex; }\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.correct").value(true));

        mockMvc.perform(post("/api/lab/check")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"maTH\": 202, \"answer\": \"Sai\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.correct").value(false));
    }
}
