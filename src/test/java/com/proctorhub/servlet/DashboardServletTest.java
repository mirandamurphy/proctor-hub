package com.proctorhub.servlet;


import com.proctorhub.model.User;
import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DashboardServletTest {

    @Mock private HttpServletRequest req;
    @Mock private HttpServletResponse resp;
    @Mock private HttpSession session;
    @Mock private RequestDispatcher dispatcher;
    @Mock private User mockUser;

    @InjectMocks private DashboardServlet servlet;

    @Test
    void doGet_shouldRedirectToLogin_whenSessionIsNull() throws Exception {
        when(req.getSession(false)).thenReturn(null);
        when(req.getContextPath()).thenReturn("/proctorhub");

        servlet.doGet(req, resp);
        verify(resp).sendRedirect("/proctorhub/login");
    }

    @Test
    void doGet_shouldRedirectToLogin_whenUserAttributeIsNull() throws Exception {
        when(req.getSession(false)).thenReturn(session);
        when(session.getAttribute("user")).thenReturn(null);
        when(req.getContextPath()).thenReturn("/proctorhub");

        servlet.doGet(req, resp);
        verify(resp).sendRedirect("/proctorhub/login");
    }

    @Test
    void doGet_shouldNeverForwardToDashboard_whenSessionIsNull() throws Exception {
        when(req.getSession(false)).thenReturn(null);
        when(req.getContextPath()).thenReturn("/proctorhub");

        servlet.doGet(req, resp);
        verify(req, never()).getRequestDispatcher(anyString());
    }

    @Test
    void doGet_shouldSetNoCacheHeadersAndForwardToDashboard_whenSessionIsValid() throws Exception {
        when(req.getSession(false)).thenReturn(session);
        when(session.getAttribute("user")).thenReturn(mockUser);
        when(mockUser.getEmail()).thenReturn("test@example.com");
        when(mockUser.getFirstName()).thenReturn("Sally");
        when(req.getRequestDispatcher("/WEB-INF/views/dashboard.jsp")).thenReturn(dispatcher);

        servlet.doGet(req, resp);

        verify(resp).setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        verify(resp).setHeader("Pragma", "no-cache");
        verify(resp).setHeader("Expires", "0");
        verify(dispatcher).forward(req, resp);
    }

    @Test
    void doGet_shouldSetEmailAndFirstNameRequestAttributes_whenSessionIsValid() throws Exception {
        when(req.getSession(false)).thenReturn(session);
        when(session.getAttribute("user")).thenReturn(mockUser);
        when(mockUser.getEmail()).thenReturn("test@example.com");
        when(mockUser.getFirstName()).thenReturn("Sally");
        when(req.getRequestDispatcher("/WEB-INF/views/dashboard.jsp")).thenReturn(dispatcher);

        servlet.doGet(req, resp);

        verify(req).setAttribute("email", "test@example.com");
        verify(req).setAttribute("firstName", "Sally");
    }

    @Test
    void doGet_shouldNeverRedirectToLogin_whenSessionIsValid() throws Exception {
        when(req.getSession(false)).thenReturn(session);
        when(session.getAttribute("user")).thenReturn(mockUser);
        when(mockUser.getEmail()).thenReturn("test@example.com");
        when(mockUser.getFirstName()).thenReturn("Sally");
        when(req.getRequestDispatcher("/WEB-INF/views/dashboard.jsp")).thenReturn(dispatcher);

        servlet.doGet(req, resp);

        verify(resp, never()).sendRedirect(anyString());
    }
}