package com.example.demo;

import com.example.demo.config.AdminAuthFilter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class AdminAuthFilterWhiteBoxTest {

    private AdminAuthFilter filter;
    private HttpServletRequest request;
    private HttpServletResponse response;
    private FilterChain chain;

    @BeforeEach
    void setUp() {
        filter = new AdminAuthFilter();
        request = mock(HttpServletRequest.class);
        response = mock(HttpServletResponse.class);
        chain = mock(FilterChain.class);
    }

    @Test
    @DisplayName("WB-F01 - URI null")
    void wbF01UriNull() throws Exception {
        when(request.getRequestURI()).thenReturn(null);

        filter.doFilter(request, response, chain);

        verify(chain).doFilter(request, response);
        verify(response, never()).sendRedirect(anyString());
    }

    @Test
    @DisplayName("WB-F02 - URI public")
    void wbF02PublicUri() throws Exception {
        when(request.getRequestURI()).thenReturn("/danhmuc/1");

        filter.doFilter(request, response, chain);

        verify(chain).doFilter(request, response);
        verify(request, never()).getSession(false);
    }

    @Test
    @DisplayName("WB-F03 - Admin chua dang nhap")
    void wbF03AdminWithoutSession() throws Exception {
        when(request.getRequestURI()).thenReturn("/admin");
        when(request.getContextPath()).thenReturn("");
        when(request.getSession(false)).thenReturn(null);

        filter.doFilter(request, response, chain);

        verify(response).sendRedirect("/login");
        verify(chain, never()).doFilter(request, response);
    }

    @Test
    @DisplayName("WB-F04 - Thuoc tinh session thieu")
    void wbF04MissingSessionAttribute() throws Exception {
        HttpSession session = mock(HttpSession.class);
        when(request.getRequestURI()).thenReturn("/admin/baihoc/save");
        when(request.getContextPath()).thenReturn("");
        when(request.getSession(false)).thenReturn(session);
        when(session.getAttribute(AdminAuthFilter.ADMIN_SESSION_KEY)).thenReturn(null);

        filter.doFilter(request, response, chain);

        verify(response).sendRedirect("/login");
        verify(chain, never()).doFilter(request, response);
    }

    @Test
    @DisplayName("WB-F05 - Session false")
    void wbF05FalseSessionAttribute() throws Exception {
        HttpSession session = mock(HttpSession.class);
        when(request.getRequestURI()).thenReturn("/admin");
        when(request.getContextPath()).thenReturn("");
        when(request.getSession(false)).thenReturn(session);
        when(session.getAttribute(AdminAuthFilter.ADMIN_SESSION_KEY)).thenReturn(Boolean.FALSE);

        filter.doFilter(request, response, chain);

        verify(response).sendRedirect("/login");
        verify(chain, never()).doFilter(request, response);
    }

    @Test
    @DisplayName("WB-F06 - Session true")
    void wbF06TrueSessionAttribute() throws Exception {
        HttpSession session = mock(HttpSession.class);
        when(request.getRequestURI()).thenReturn("/admin");
        when(request.getSession(false)).thenReturn(session);
        when(session.getAttribute(AdminAuthFilter.ADMIN_SESSION_KEY)).thenReturn(Boolean.TRUE);

        filter.doFilter(request, response, chain);

        verify(chain).doFilter(request, response);
        verify(response, never()).sendRedirect(anyString());
    }

    @Test
    @DisplayName("WB-F07 - startsWith khop qua rong")
    void wbF07BroadPrefix() throws Exception {
        when(request.getRequestURI()).thenReturn("/administrator");
        when(request.getContextPath()).thenReturn("");
        when(request.getSession(false)).thenReturn(null);

        filter.doFilter(request, response, chain);

        verify(response).sendRedirect("/login");
        verify(chain, never()).doFilter(request, response);
    }

    @Test
    @DisplayName("WB-F08 - Context path khong khop [DEF-01]")
    void wbF08ContextPathMismatch() throws Exception {
        when(request.getRequestURI()).thenReturn("/app/admin");
        when(request.getContextPath()).thenReturn("/app");

        filter.doFilter(request, response, chain);

        verify(chain).doFilter(request, response);
    }

    @Test
    @DisplayName("WB-F09 - POST admin xoa khi chua dang nhap")
    void wbF09DeleteWithoutSession() throws Exception {
        when(request.getRequestURI()).thenReturn("/admin/baihoc/delete/101");
        when(request.getContextPath()).thenReturn("");
        when(request.getSession(false)).thenReturn(null);

        filter.doFilter(request, response, chain);

        verify(response).sendRedirect("/login");
        verify(chain, never()).doFilter(request, response);
    }
}
