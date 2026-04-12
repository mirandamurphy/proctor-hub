package com.proctorhub.servlet;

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
public class RegistrationServletTest {

    @Mock private UserAccountService userAccountService;
    @Mock private HttpServletRequest req;
    @Mock private HttpServletResponse resp;
    @Mock private HttpSession session;
    @Mock private RequestDispatcher dispatcher;

    @InjectMocks private RegistrationServlet servlet;


    @Test
    void doGet_shouldForwardToRegisterJsp() throws Exception {
        when(req.getRequestDispatcher("/WEB-INF/views/register.jsp")).thenReturn(dispatcher);
        servlet.doGet(req, resp);
        verify(dispatcher).forward(req, resp);
    }

    @Test
    void doPost_shouldSetSessionAttributesAndRedirectToVerify_whenRegistrationSucceeds() throws Exception {
        when(req.getParameter("instId")).thenReturn("3636038");
        when(req.getParameter("firstName")).thenReturn("Sally");
        when(req.getParameter("lastName")).thenReturn("Smith");
        when(req.getParameter("email")).thenReturn("test@example.com");
        when(req.getParameter("password")).thenReturn("password");
        when(req.getParameter("confirmPassword")).thenReturn("password");
        when(userAccountService.registerUser(
                "test@example.com",
                "password",
                "password",
                "3636038",
                "Sally", "Smith"))
                .thenReturn("token=");
        when(req.getSession()).thenReturn(session);
        when(req.getContextPath()).thenReturn("/proctorhub");

        servlet.doPost(req, resp);

        verify(session).setAttribute("token", "token=");
        verify(session).setAttribute("email", "test@example.com");
        verify(session).setAttribute("instId", "3636038");
        verify(resp).sendRedirect(req.getContextPath() + "/verify");
    }

    @Test
    void doPost_shouldSetAlertMessageAndForwardToRegisterJsp_whenIllegalArgumentExceptionThrown() throws Exception {
        when(req.getParameter("instId")).thenReturn("3636038");
        when(req.getParameter("firstName")).thenReturn("Sally");
        when(req.getParameter("lastName")).thenReturn("Smith");
        when(req.getParameter("email")).thenReturn("test@example.com");
        when(req.getParameter("password")).thenReturn("password");
        when(req.getParameter("confirmPassword")).thenReturn("password");
        when(userAccountService
                .registerUser(
                        anyString(),
                        anyString(),
                        anyString(),
                        anyString(),
                        anyString(), anyString()))
                .thenThrow(new IllegalArgumentException("Email already registered to an account"));
        when(req.getRequestDispatcher("/WEB-INF/views/register.jsp")).thenReturn(dispatcher);

        servlet.doPost(req, resp);

        verify(req).setAttribute("alertMessage", "Email already registered to an account");
        verify(dispatcher).forward(req, resp);
    }

    @Test
    void doPost_shouldNeverRedirect_whenRegistrationFails() throws Exception {
        when(req.getParameter("instId")).thenReturn("3636038");
        when(req.getParameter("firstName")).thenReturn("Sally");
        when(req.getParameter("lastName")).thenReturn("Smith");
        when(req.getParameter("email")).thenReturn("test@example.com");
        when(req.getParameter("password")).thenReturn("password");
        when(req.getParameter("confirmPassword")).thenReturn("password");
        when(userAccountService
                .registerUser(
                        anyString(),
                        anyString(),
                        anyString(),
                        anyString(),
                        anyString(), anyString()))
                .thenThrow(new IllegalArgumentException("Invalid input"));
        when(req.getRequestDispatcher("/WEB-INF/views/register.jsp")).thenReturn(dispatcher);

        servlet.doPost(req, resp);

        verify(resp, never()).sendRedirect(anyString());
    }
}
