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


import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.json.bind.*;

public class TransformToJson extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {

        String parameter = req.getParameter("parameter");
        TestClass testClass = new TestClass();
        testClass.setParameter(parameter);

        Jsonb jsonb = JsonbBuilder.create();
        resp.getWriter().println(jsonb.toJson(testClass));
    }
}
