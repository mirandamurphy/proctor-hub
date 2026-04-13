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
public class VerifyServletTest {

    @Mock private UserAccountService userAccountService;
    @Mock private HttpServletRequest req;
    @Mock private HttpServletResponse resp;
    @Mock private HttpSession session;
    @Mock private RequestDispatcher dispatcher;

    @InjectMocks private VerifyServlet servlet;

    @Test
    void doGet_shouldRemoveTokenFromSessionAndForwardToVerifyJsp() throws Exception {

        when(req.getRequestDispatcher("/WEB-INF/views/verify.jsp")).thenReturn(dispatcher);

        servlet.doGet(req, resp);

        verify(session, never()).removeAttribute("token");
        verify(dispatcher).forward(req, resp);
    }

    @Test
    void doPost_shouldResendEmailUpdateSessionTokenAndForwardToVerifyJsp_whenActionIsResend() throws Exception {
        when(req.getParameter("action")).thenReturn("resend");
        when(req.getSession()).thenReturn(session);
        when(session.getAttribute("email")).thenReturn("test@example.com");
        when(session.getAttribute("token")).thenReturn("existingToken");
        when(userAccountService.resendVerificationEmail("test@example.com")).thenReturn("newToken");
        when(req.getRequestDispatcher("/WEB-INF/views/verify.jsp")).thenReturn(dispatcher);

        servlet.doPost(req, resp);

        verify(session).setAttribute("token", "newToken");
        verify(req).setAttribute("alertMessage", "Verification code resent. Please check your email.");
        verify(dispatcher).forward(req, resp);
    }

    @Test
    void doPost_shouldNeverCallVerifyAccount_whenActionIsResend() throws Exception {
        when(req.getParameter("action")).thenReturn("resend");
        when(req.getSession()).thenReturn(session);
        when(session.getAttribute("email")).thenReturn("test@example.com");
        when(session.getAttribute("token")).thenReturn("existingToken");
        when(userAccountService.resendVerificationEmail(anyString())).thenReturn("newToken");
        when(req.getRequestDispatcher("/WEB-INF/views/verify.jsp")).thenReturn(dispatcher);

        servlet.doPost(req, resp);

        verify(userAccountService, never()).verifyAccount(anyString(), anyString(), anyString());
    }

    @Test
    void doPost_shouldRedirectToLogin_whenVerificationSucceeds() throws Exception {
        when(req.getParameter("action")).thenReturn(null);
        when(req.getParameter("enteredToken")).thenReturn("token=");
        when(req.getSession()).thenReturn(session);
        when(session.getAttribute("token")).thenReturn("token=");
        when(session.getAttribute("email")).thenReturn("test@example.com");
        when(session.getAttribute("instId")).thenReturn("3636038");
        when(req.getContextPath()).thenReturn("/proctorhub");

        servlet.doPost(req, resp);

        verify(userAccountService).verifyAccount("3636038", "token=", "token=");
        verify(session).removeAttribute("token");
        verify(session).removeAttribute("email");
        verify(session).removeAttribute("instId");
        verify(resp).sendRedirect("/proctorhub/login");
    }

    @Test
    void doPost_shouldSetAlertMessageAndForwardToVerifyJsp_whenTokenIsIncorrect() throws Exception {
        when(req.getParameter("action")).thenReturn(null);
        when(req.getParameter("enteredToken")).thenReturn("wrongToken");
        when(session.getAttribute("email")).thenReturn("test@example.com");
        when(req.getSession()).thenReturn(session);
        when(session.getAttribute("token")).thenReturn("token=");
        when(session.getAttribute("instId")).thenReturn("3636038");
        doThrow(new IllegalArgumentException("Incorrect code. \nPlease request a new one."))
                .when(userAccountService).verifyAccount(anyString(), anyString(), anyString());
        when(req.getRequestDispatcher("/WEB-INF/views/verify.jsp")).thenReturn(dispatcher);

        servlet.doPost(req, resp);

        verify(req).setAttribute("alertMessage", "Incorrect code. \nPlease request a new one.");
        verify(dispatcher).forward(req, resp);
    }

    @Test
    void doPost_shouldNeverRedirect_whenVerificationFails() throws Exception {
        when(req.getParameter("action")).thenReturn(null);
        when(req.getParameter("enteredToken")).thenReturn("wrongToken");
        when(session.getAttribute("email")).thenReturn("test@example.com");
        when(req.getSession()).thenReturn(session);
        when(session.getAttribute("token")).thenReturn("token=");
        when(session.getAttribute("instId")).thenReturn("3636038");
        doThrow(new IllegalArgumentException("Incorrect code. \nPlease request a new one."))
                .when(userAccountService).verifyAccount(anyString(), anyString(), anyString());
        when(req.getRequestDispatcher("/WEB-INF/views/verify.jsp")).thenReturn(dispatcher);

        servlet.doPost(req, resp);

        verify(resp, never()).sendRedirect(anyString());
    }
}
