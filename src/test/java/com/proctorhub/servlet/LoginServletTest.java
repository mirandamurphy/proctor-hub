package com.proctorhub.servlet;

import com.proctorhub.model.User;
import com.proctorhub.service.UserAccountService;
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
public class LoginServletTest {

    @Mock
    private UserAccountService userAccountService;
    @Mock
    private HttpServletRequest req;
    @Mock
    private HttpServletResponse resp;
    @Mock
    private HttpSession session;
    @Mock
    private RequestDispatcher dispatcher;
    @Mock
    private User mockUser;

    @InjectMocks
    private LoginServlet servlet;

    @Test
    void doGet_shouldForwardToLoginJsp() throws Exception {
        when(req.getRequestDispatcher("/WEB-INF/views/login.jsp")).thenReturn(dispatcher);
        servlet.doGet(req, resp);
        verify(dispatcher).forward(req, resp);
    }

    @Test
    void doPost_shouldSetUserSessionAndRedirectToDashboard_whenLoginSucceeds() throws Exception {
        when(req.getParameter("email")).thenReturn("test@example.com");
        when(req.getParameter("password")).thenReturn("password");
        when(mockUser.getFirstName()).thenReturn("Sally");
        when(userAccountService.login("test@example.com", "password")).thenReturn(mockUser);
        when(req.getSession()).thenReturn(session);
        when(req.getContextPath()).thenReturn("/proctorhub");

        servlet.doPost(req, resp);

        verify(session).setAttribute("user", mockUser);
        verify(session).setAttribute("firstName", "Sally");
        verify(resp).sendRedirect("/proctorhub/dashboard");
    }

    @Test
    void doPost_shouldSetAlertMessageAndForwardToLoginJsp_whenCredentialsAreInvalid() throws Exception {
        when(req.getParameter("email")).thenReturn("test@example.com");
        when(req.getParameter("password")).thenReturn("password");
        when(userAccountService.login(anyString(), anyString()))
                .thenThrow(new IllegalArgumentException("An incorrect email or password was entered"));
        when(req.getRequestDispatcher("/WEB-INF/views/login.jsp")).thenReturn(dispatcher);

        servlet.doPost(req, resp);

        verify(req).setAttribute("alertMessage", "An incorrect email or password was entered");
        verify(dispatcher).forward(req, resp);
    }

    @Test
    void doPost_shouldSetAlertMessageAndForwardToLoginJsp_whenAccountIsNotVerified() throws Exception {
        when(req.getParameter("email")).thenReturn("test@example.com");
        when(req.getParameter("password")).thenReturn("password");
        when(userAccountService.login(anyString(), anyString()))
                .thenThrow(new IllegalArgumentException("Account is not verified.\nPlease verify account by email."));
        when(req.getRequestDispatcher("/WEB-INF/views/login.jsp")).thenReturn(dispatcher);

        servlet.doPost(req, resp);

        verify(req).setAttribute("alertMessage", "Account is not verified.\nPlease verify account by email.");
        verify(dispatcher).forward(req, resp);
    }

    @Test
    void doPost_shouldNeverSetSessionAttributes_whenLoginFails() throws Exception {
        when(req.getParameter("email")).thenReturn("test@example.com");
        when(req.getParameter("password")).thenReturn("password");
        when(userAccountService.login(anyString(), anyString()))
                .thenThrow(new IllegalArgumentException("An incorrect email or password was entered"));
        when(req.getRequestDispatcher("/WEB-INF/views/login.jsp")).thenReturn(dispatcher);

        servlet.doPost(req, resp);

        verify(session, never()).setAttribute(anyString(), any());
    }

}