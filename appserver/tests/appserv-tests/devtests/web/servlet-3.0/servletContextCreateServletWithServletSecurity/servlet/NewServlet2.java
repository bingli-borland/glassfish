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


import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.HttpConstraint;
import javax.servlet.annotation.HttpMethodConstraint;
import javax.servlet.annotation.ServletSecurity;
import javax.servlet.annotation.ServletSecurity.EmptyRoleSemantic;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@ServletSecurity(value=@HttpConstraint(rolesAllowed={ "javaee" }),
    httpMethodConstraints={ @HttpMethodConstraint("GET"),
        @HttpMethodConstraint(value="OPTIONS", emptyRoleSemantic=ServletSecurity.EmptyRoleSemantic.DENY) })
public class NewServlet2 extends HttpServlet {
    private String initParamValue;
    private String myParamValue;

    public void init() throws ServletException {
        initParamValue = getServletConfig().getInitParameter(
            "servletInitParamName");
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        if (!"myServletParamValue2".equals(myParamValue)) {
            throw new ServletException("Wrong servlet instance");
        }

        if (!"servletInitParamValue2".equals(initParamValue)) {
            throw new ServletException("Missing servlet init param");
        }

        PrintWriter writer = res.getWriter();
        writer.write("g2:Hello");
    }

    public void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        PrintWriter writer = res.getWriter();
        writer.write("p2:Hello, " + req.getRemoteUser() + "\n");
    }

    protected void doOptions(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        PrintWriter writer = res.getWriter();
        writer.write("o2:Hello, " + req.getRemoteUser() + "\n");
    }

    public void setMyParameter(String value) {
        myParamValue = value;
    }

}
