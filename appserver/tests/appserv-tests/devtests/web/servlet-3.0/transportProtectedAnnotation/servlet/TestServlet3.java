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
import javax.servlet.annotation.ServletSecurity.TransportGuarantee;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/myurl3")
@ServletSecurity(value=@HttpConstraint(rolesAllowed={ "javaee" } ),
        httpMethodConstraints={ @HttpMethodConstraint(value="GET", rolesAllowed={ "javaee" }, transportGuarantee=TransportGuarantee.CONFIDENTIAL),
        @HttpMethodConstraint(value="TRACE", rolesAllowed={ "javaee" }, transportGuarantee=TransportGuarantee.NONE)} )
public class TestServlet3 extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        PrintWriter writer = res.getWriter();
        writer.write("g:Hello:" + req.getRemoteUser() + ":" + req.isSecure());
    }

    protected void doTrace(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        PrintWriter writer = res.getWriter();
        writer.write("t:Hello:" + req.getRemoteUser() + ":" + req.isSecure());
    }
}
