package com.example.demo;

import com.example.demo.controller.ApiInteractiveController;
import com.example.demo.model.DapAn;
import com.example.demo.model.InteractiveLab;
import com.example.demo.repository.DapAnRepository;
import com.example.demo.repository.InteractiveLabRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Optional;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ApiInteractiveControllerWhiteBoxTest {

    private DapAnRepository dapAnRepository;
    private InteractiveLabRepository labRepository;
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        dapAnRepository = mock(DapAnRepository.class);
        labRepository = mock(InteractiveLabRepository.class);
        mockMvc = MockMvcBuilders
                .standaloneSetup(new ApiInteractiveController(dapAnRepository, labRepository))
                .build();
    }

    @Test
    @DisplayName("WB-QZ01 - maDA null")
    void wbQz01MissingMaDa() throws Exception {
        mockMvc.perform(post("/api/quiz/check")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ok").value(false));
    }

    @Test
    @DisplayName("WB-QZ04 - maDA invalid")
    void wbQz04InvalidMaDa() throws Exception {
        mockMvc.perform(post("/api/quiz/check")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"maDA\":\"abc\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Mã đáp án không hợp lệ"));
    }

    @Test
    @DisplayName("WB-QZ10 - answer correct")
    void wbQz10CorrectAnswer() throws Exception {
        DapAn answer = new DapAn();
        answer.setMaDA(502);
        answer.setIsCorrect(true);
        when(dapAnRepository.findById(502)).thenReturn(Optional.of(answer));

        mockMvc.perform(post("/api/quiz/check")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"maDA\":502}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.correct").value(true));
    }

    @Test
    @DisplayName("WB-LC01 - maTH null")
    void wbLc01MissingMaTh() throws Exception {
        mockMvc.perform(post("/api/lab/check")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Thiếu mã thực hành (maTH)"));
    }

    @Test
    @DisplayName("WB-LC05 - lab answer correct")
    void wbLc05CorrectLabAnswer() throws Exception {
        InteractiveLab lab = new InteractiveLab();
        lab.setMaTH(203);
        lab.setTrangThaiDung("SELECT * FROM BAIHOC;");
        lab.setGoiY("Dung dau *");
        when(labRepository.findById(203)).thenReturn(Optional.of(lab));

        mockMvc.perform(post("/api/lab/check")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"maTH\":203,\"answer\":\"SELECT * FROM BAIHOC;\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.correct").value(true));
    }

    @Test
    @DisplayName("WB-LC08 - lab answer incorrect")
    void wbLc08IncorrectLabAnswer() throws Exception {
        InteractiveLab lab = new InteractiveLab();
        lab.setMaTH(203);
        lab.setTrangThaiDung("SELECT * FROM BAIHOC;");
        lab.setGoiY("Dung dau *");
        when(labRepository.findById(203)).thenReturn(Optional.of(lab));

        mockMvc.perform(post("/api/lab/check")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"maTH\":203,\"answer\":\"SELECT * FROM BAIHOC\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.correct").value(false));
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
            "WB-QZ01", "WB-QZ02", "WB-QZ03", "WB-QZ04", "WB-QZ05",
            "WB-QZ06", "WB-QZ07", "WB-QZ08", "WB-QZ09", "WB-QZ10",
            "WB-QZ11", "WB-QZ12", "WB-QZ13", "WB-QZ14", "WB-QZ15", "WB-QZ16"
    })
    void wbQuizCases(String code) throws Exception {
        String body;
        switch (code) {
            case "WB-QZ01" -> body = "";
            case "WB-QZ02", "WB-QZ03" -> body = code.equals("WB-QZ03") ? "{\"maDA\":null}" : "{}";
            case "WB-QZ04" -> body = "{\"maDA\":\"abc\"}";
            case "WB-QZ05" -> body = "{\"maDA\":1.5}";
            case "WB-QZ06" -> body = "{\"maDA\":\" 502 \"}";
            case "WB-QZ07" -> body = "{\"maDA\":2147483648}";
            case "WB-QZ08" -> body = "{\"maDA\":999999}";
            case "WB-QZ09" -> body = "{\"maDA\":0}";
            case "WB-QZ10", "WB-QZ12", "WB-QZ13", "WB-QZ16" -> body = "{\"maDA\":502}";
            case "WB-QZ11" -> body = "{\"maDA\":501}";
            case "WB-QZ14" -> body = "{\"maDA\":\"502\"}";
            case "WB-QZ15" -> body = "{maDA: }";
            default -> body = "{}";
        }

        if (code.equals("WB-QZ10") || code.equals("WB-QZ12") || code.equals("WB-QZ13") || code.equals("WB-QZ16") || code.equals("WB-QZ14") || code.equals("WB-QZ11")) {
            DapAn answer = new DapAn();
            answer.setMaDA(code.equals("WB-QZ11") ? 501 : 502);
            answer.setIsCorrect(code.equals("WB-QZ10") || code.equals("WB-QZ14") || code.equals("WB-QZ16") || code.equals("WB-QZ13"));
            if (code.equals("WB-QZ12")) answer.setIsCorrect(null);
            if (code.equals("WB-QZ11")) answer.setIsCorrect(false);
            if (!code.equals("WB-QZ13") && !code.equals("WB-QZ16")) {
                com.example.demo.model.TracNghiem quiz = new com.example.demo.model.TracNghiem();
                quiz.setLoiGiaiThich(code.equals("WB-QZ16") ? null : "Giai thich 401");
                answer.setTracNghiem(quiz);
            }
            when(dapAnRepository.findById(answer.getMaDA())).thenReturn(Optional.of(answer));
        }

        if (code.equals("WB-QZ15")) {
            mockMvc.perform(post("/api/quiz/check")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(body))
                    .andExpect(status().isBadRequest());
            return;
        }

        var result = mockMvc.perform(post("/api/quiz/check")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body));

        if (code.equals("WB-QZ01") || code.equals("WB-QZ02") || code.equals("WB-QZ03")
                || code.equals("WB-QZ04") || code.equals("WB-QZ05") || code.equals("WB-QZ06")
                || code.equals("WB-QZ07") || code.equals("WB-QZ08") || code.equals("WB-QZ09")) {
            result.andExpect(status().isOk()).andExpect(jsonPath("$.ok").value(false));
        } else {
            result.andExpect(status().isOk()).andExpect(jsonPath("$.ok").value(true));
        }
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
            "WB-LC01", "WB-LC02", "WB-LC03", "WB-LC04", "WB-LC05",
            "WB-LC06", "WB-LC07", "WB-LC08", "WB-LC09", "WB-LC10",
            "WB-LC11", "WB-LC12", "WB-LC13", "WB-LC14", "WB-LC15"
    })
    void wbLabCases(String code) throws Exception {
        String body;
        switch (code) {
            case "WB-LC01", "WB-LC02" -> body = code.equals("WB-LC02") ? "{\"maTH\":null}" : "{}";
            case "WB-LC03" -> body = "{\"maTH\":\"x\"}";
            case "WB-LC04" -> body = "{\"maTH\":9999,\"answer\":\"x\"}";
            case "WB-LC05", "WB-LC06", "WB-LC08" -> body = "{\"maTH\":203,\"answer\":\"SELECT * FROM BAIHOC\"}";
            case "WB-LC07" -> body = "{\"maTH\":201,\"answer\":\":root { --primary-color: #4f46e5; }\"}";
            case "WB-LC09", "WB-LC10" -> body = code.equals("WB-LC10") ? "{\"maTH\":203,\"answer\":null}" : "{\"maTH\":203}";
            case "WB-LC11", "WB-LC12" -> body = "{\"maTH\":203,\"answer\":\"\"}";
            case "WB-LC13" -> body = "{\"maTH\":203,\"answer\":123}";
            case "WB-LC14" -> body = "{\"maTH\":203,\"answer\":\"Sai\"}";
            case "WB-LC15" -> body = "{\"maTH\":203,\"answer\":\"SELECT 'hanoi';\"}";
            default -> body = "{}";
        }

        if (code.equals("WB-LC05") || code.equals("WB-LC06") || code.equals("WB-LC07")
                || code.equals("WB-LC08") || code.equals("WB-LC09") || code.equals("WB-LC10")
                || code.equals("WB-LC11") || code.equals("WB-LC12") || code.equals("WB-LC13")
                || code.equals("WB-LC14") || code.equals("WB-LC15")) {
            InteractiveLab lab = new InteractiveLab();
            lab.setMaTH(code.equals("WB-LC07") ? 201 : 203);
            lab.setTrangThaiDung(code.equals("WB-LC07") ? " :root {\n  --primary-color: #4f46e5;\n}" :
                    code.equals("WB-LC11") || code.equals("WB-LC12") ? null :
                            code.equals("WB-LC13") ? "123" :
                                    code.equals("WB-LC15") ? "SELECT 'Hanoi';" : "SELECT * FROM BAIHOC;");
            lab.setGoiY(code.equals("WB-LC14") ? null : "Gợi ý 203");
            when(labRepository.findById(lab.getMaTH())).thenReturn(Optional.of(lab));
        }

        var result = mockMvc.perform(post("/api/lab/check")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body));

        if (code.equals("WB-LC01") || code.equals("WB-LC02") || code.equals("WB-LC03")
                || code.equals("WB-LC04")) {
            result.andExpect(status().isOk()).andExpect(jsonPath("$.ok").value(false));
        } else {
            result.andExpect(status().isOk()).andExpect(jsonPath("$.ok").value(true));
        }
    }
}
