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

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * @author bhavanishankar@java.net
 */

@WebServlet(name="SecureWebAppTestServlet", urlPatterns = "/SecureWebAppTestServlet")
public class SecureWebAppTestServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest httpServletRequest,
                         HttpServletResponse httpServletResponse) throws ServletException, IOException {
        PrintWriter out = httpServletResponse.getWriter();

        print("\n[OUTPUT from SecureWebAppTestServlet]", out);
        print("[Hi from SecureWebAppTestServlet]", out);

        String sysProp = System.getProperty("com.astra.enterprise.embedded.greeting");
        print("[System property com.astra.enterprise.embedded.greeting = " + sysProp + "]", out);
        if(!"Hi from BHAVANI".equals(sysProp)) {
            httpServletResponse.sendError(500,
                    "System property com.astra.enterprise.embedded.greeting not found");
            return;
        }

        Boolean directClassLoading = Boolean.getBoolean("ANTLR_USE_DIRECT_CLASS_LOADING");
        print("[System property ANTLR_USE_DIRECT_CLASS_LOADING = " +
                System.getProperty("ANTLR_USE_DIRECT_CLASS_LOADING") + "]", out);
        if(!directClassLoading) {
            httpServletResponse.sendError(500,
                    "System property ANTLR_USE_DIRECT_CLASS_LOADING is not set");
            return;
        }
        print("[End of OUTPUT from SecureWebAppTestServlet]", out);
        
        out.flush();
        out.close();
    }

    private void print(String msg, PrintWriter out) {
        out.println(msg);
        System.out.println(msg);
    }
}
