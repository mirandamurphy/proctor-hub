package com.proctorhub.servlet;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class LogoutServletTest {

    @Mock private HttpServletRequest req;
    @Mock private HttpServletResponse resp;
    @Mock private HttpSession session;

    @InjectMocks private LogoutServlet servlet;

    @Test
    void doGet_shouldInvalidateSessionAndRedirectToIndex_whenSessionExists() throws Exception {
        when(req.getSession(false)).thenReturn(session);
        when(req.getContextPath()).thenReturn("/proctorhub");

        servlet.doGet(req, resp);

        verify(session).invalidate();
        verify(resp).sendRedirect("/proctorhub/index.jsp");
    }

    @Test
    void doGet_shouldStillRedirectToIndex_whenNoSessionExists() throws Exception {
        when(req.getSession(false)).thenReturn(null);
        when(req.getContextPath()).thenReturn("/proctorhub");

        servlet.doGet(req, resp);

        verify(session, never()).invalidate();
        verify(resp).sendRedirect("/proctorhub/index.jsp");
    }

    @Test
    void doGet_shouldSetNoCacheHeaders_whenLoggingOut() throws Exception {
        when(req.getSession(false)).thenReturn(session);
        when(req.getContextPath()).thenReturn("/proctorhub");

        servlet.doGet(req, resp);

        verify(resp).setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        verify(resp).setHeader("Pragma", "no-cache");
        verify(resp).setHeader("Expires", "0");
    }

    @Test
    void doGet_shouldSetCacheHeadersBeforeRedirect_whenLoggingOut() throws Exception {
        when(req.getSession(false)).thenReturn(null);
        when(req.getContextPath()).thenReturn("/proctorhub");
        InOrder inOrder = inOrder(resp);

        servlet.doGet(req, resp);

        inOrder.verify(resp).setHeader(eq("Cache-Control"), anyString());
        inOrder.verify(resp).sendRedirect(anyString());
    }
}