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


package gf;

import java.io.IOException;
import javax.annotation.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;

@WebServlet(name = "TestServlet", urlPatterns = {"/TestServlet"})
public class TestServlet extends HttpServlet {
    // Testing various ways in which managed beans can be injected
    @Resource FooManagedBean fmb;
    @Resource BarManagedBean bmb;

    @Resource(lookup="java:module/foomanagedbean") FooManagedBean fmb1;
    @Resource(lookup="java:app/deployment-ejb31-jndivalidation-resourceref-CorrectManagedBean-web/barmanagedbean") BarManagedBean bmb1;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }
}
