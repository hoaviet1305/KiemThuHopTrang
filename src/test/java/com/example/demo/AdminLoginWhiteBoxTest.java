package com.example.demo;

import com.example.demo.config.AdminAuthFilter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ActiveProfiles("test")
class AdminLoginWhiteBoxTest {

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private AdminAuthFilter authFilter;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context)
                .addFilters(authFilter)
                .build();
    }

    @Test
    @DisplayName("WB-LP01 - Dang nhap neu session da xac thuc")
    void wbLp01() throws Exception {
        MockHttpSession session = new MockHttpSession();
        session.setAttribute(AdminAuthFilter.ADMIN_SESSION_KEY, true);
        mockMvc.perform(get("/login").session(session))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin"));
    }

    @Test
    @DisplayName("WB-LP02 - Session moi")
    void wbLp02() throws Exception {
        mockMvc.perform(get("/login"))
                .andExpect(status().isOk())
                .andExpect(view().name("login"))
                .andExpect(model().attributeDoesNotExist("error"));
    }

    @Test
    @DisplayName("WB-LP03 - Session FALSE")
    void wbLp03() throws Exception {
        MockHttpSession session = new MockHttpSession();
        session.setAttribute(AdminAuthFilter.ADMIN_SESSION_KEY, Boolean.FALSE);
        mockMvc.perform(get("/login").session(session))
                .andExpect(status().isOk())
                .andExpect(view().name("login"));
    }

    @Test
    @DisplayName("WB-LG01 - Dang nhap dung")
    void wbLg01() throws Exception {
        MvcResult result = mockMvc.perform(post("/login")
                        .param("username", "admin")
                        .param("password", "admin123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin"))
                .andReturn();
        MockHttpSession session = (MockHttpSession) result.getRequest().getSession(false);
        assertTrue(Boolean.TRUE.equals(session.getAttribute(AdminAuthFilter.ADMIN_SESSION_KEY)));
        assertTrue("admin".equals(session.getAttribute("ADMIN_USER")));
    }

    @Test
    @DisplayName("WB-LG02 - Mat khau sai")
    void wbLg02() throws Exception {
        mockMvc.perform(post("/login")
                        .param("username", "admin")
                        .param("password", "sai"))
                .andExpect(status().isOk())
                .andExpect(view().name("login"))
                .andExpect(model().attributeExists("error"));
    }

    @Test
    @DisplayName("WB-LG03 - Username sai")
    void wbLg03() throws Exception {
        mockMvc.perform(post("/login")
                        .param("username", "root")
                        .param("password", "admin123"))
                .andExpect(status().isOk())
                .andExpect(view().name("login"))
                .andExpect(model().attributeExists("error"));
    }

    @Test
    @DisplayName("WB-LG04 - Ca hai sai")
    void wbLg04() throws Exception {
        mockMvc.perform(post("/login")
                        .param("username", "root")
                        .param("password", "sai"))
                .andExpect(status().isOk())
                .andExpect(view().name("login"))
                .andExpect(model().attributeExists("error"));
    }

    @Test
    @DisplayName("WB-LG05 - Username phan biet hoa thuong")
    void wbLg05() throws Exception {
        mockMvc.perform(post("/login")
                        .param("username", "Admin")
                        .param("password", "admin123"))
                .andExpect(status().isOk())
                .andExpect(view().name("login"))
                .andExpect(model().attributeExists("error"));
    }

    @Test
    @DisplayName("WB-LG06 - Password rong")
    void wbLg06() throws Exception {
        mockMvc.perform(post("/login")
                        .param("username", "admin")
                        .param("password", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("login"))
                .andExpect(model().attributeExists("error"));
    }

    @Test
    @DisplayName("WB-LG07 - Thieu tham so password")
    void wbLg07() throws Exception {
        mockMvc.perform(post("/login").param("username", "admin"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("WB-LG08 - Session giu duoc den /admin")
    void wbLg08() throws Exception {
        MvcResult login = mockMvc.perform(post("/login")
                        .param("username", "admin")
                        .param("password", "admin123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin"))
                .andReturn();
        MockHttpSession session = (MockHttpSession) login.getRequest().getSession(false);

        mockMvc.perform(get("/admin").session(session))
                .andExpect(status().isOk())
                .andExpect(view().name("admin/index"));
    }
}
