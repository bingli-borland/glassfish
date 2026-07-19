/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * bing.li                            2026-07-17                              Initial version
 *
 */


package test.web;

import java.io.IOException;
import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import test.ejb.Sless;

@WebServlet(name = "TestServlet", urlPatterns = {"/TestServlet"})
public class TestServlet extends HttpServlet {
    // Portable JNDI names
    // Testing mapped name using java:global and java:app JNDI names
    @EJB(mappedName="java:global/deployment-ejb31-jndivalidation-EJBRef-RemoteRef-app/deployment-ejb31-jndivalidation-EJBRef-RemoteRef-ejb/SlessEJB")
    Sless ejb1;

    @EJB(mappedName="java:app/deployment-ejb31-jndivalidation-EJBRef-RemoteRef-ejb/SlessEJB")
    Sless ejb2;

    @EJB(mappedName="java:global/deployment-ejb31-jndivalidation-EJBRef-RemoteRef-app/deployment-ejb31-jndivalidation-EJBRef-RemoteRef-ejb/SlessEJB!test.ejb.Sless")
    Sless ejb3;

    @EJB(mappedName="java:app/deployment-ejb31-jndivalidation-EJBRef-RemoteRef-ejb/SlessEJB!test.ejb.Sless")
    Sless ejb4;

    // Non-portable jndi names
    // This should work since we have only one remote business interface
    @EJB(lookup="sless_ejb")
    Sless ejb5;

    @EJB(lookup="sless_ejb#test.ejb.Sless")
    Sless ejb6;

    // Auto-linking
    @EJB
    Sless ejb7;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }
}
