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


package com.astra.enterprise.tests.paas.basicdbteardownsql;

import javax.annotation.Resource;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

public class DbConnectionDetailsServlet extends HttpServlet{

    @Resource(mappedName = "java:app/jdbc/CoffeeRes")
    private DataSource ds = null;

    private static Map userCredentials = new HashMap<String, String>();

    static {
        userCredentials.put("APP", "APP");
        userCredentials.put("root", "mysql");
        userCredentials.put("scott", "tiger");
    }

    /**
     * Respond to a GET request for the content produced by
     * this servlet.
     *
     * @param request  The servlet request we are processing
     * @param response The servlet response we are producing
     * @throws java.io.IOException      if an input/output error occurs
     * @throws javax.servlet.ServletException if a servlet error occurs
     */
    public void doGet(HttpServletRequest request,
                      HttpServletResponse response)
            throws IOException, ServletException {

        response.setContentType("text/html");
        PrintWriter writer = response.getWriter();
        if (ds != null) {
            Statement stmt = null;
            try {
                stmt = ds.getConnection().createStatement();

	        DatabaseMetaData dbMetadata = stmt.getConnection().getMetaData();

	        writer.println(dbMetadata.getURL());
                writer.println(dbMetadata.getUserName());
                writer.println(userCredentials.get(dbMetadata.getUserName()));
            } catch (Exception ex) {
                ex.printStackTrace(writer);
            } finally {
                if (stmt != null) {
                    try {
                        stmt.getConnection().close();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }
}
