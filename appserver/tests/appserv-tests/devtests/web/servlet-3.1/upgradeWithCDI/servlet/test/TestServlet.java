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


package test;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/test")
public class TestServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        if ("isbn".equals(req.getHeader("Upgrade"))) {
            res.setStatus(101);
            res.setHeader("Upgrade", "isbn");
            res.setHeader("Connection", "Upgrade");
            System.out.println("upgraded to use ISBNHttpUpgradeHandler");
            ISBNHttpUpgradeHandler handler = req.upgrade(ISBNHttpUpgradeHandler.class);
            handler.setDebug(true);
        } else {
            res.getWriter().println("No upgrade: " + req.getHeader("Upgrade"));
        }
    }
}
