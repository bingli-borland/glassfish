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


package com.astra.enterprise.tests.embedded.localejbs;

import org.junit.runner.JUnitCore;
import org.junit.runner.Result;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

/**
 * @author bhavanishankar@dev.java.net
 */
@WebServlet(name="TesterServlet", urlPatterns="/TesterServlet")
public class TesterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest httpServletRequest,
                         HttpServletResponse httpServletResponse) throws ServletException, IOException {
        System.out.println("TesterServlet invoked");
        Result res = JUnitCore.runClasses(LocalEjbTest.class);
        if(res.getFailureCount() == 0) {
            httpServletResponse.setStatus(200, "All tests passed");
        } else {
            httpServletResponse.sendError(500, "One or more tests failed");
        }
    }
}
