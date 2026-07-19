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


package com.astra.enterprise.tests.embedded.servlet_runs_admin_cmds;

import com.astra.enterprise.embeddable.CommandResult;
import com.astra.enterprise.embeddable.CommandRunner;

import javax.annotation.Resource;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * @author bhavanishankar@dev.java.net
 */
@WebServlet(name = "RunAdminCommandsServlet",
        urlPatterns = "/RunAdminCommandsServlet")
public class RunAdminCommandsServlet extends HttpServlet {

    @Resource(mappedName = "com.astra.enterprise.embeddable.CommandRunner")
    CommandRunner cr;

    @Override
    protected void doGet(HttpServletRequest httpServletRequest,
                         HttpServletResponse httpServletResponse) throws ServletException, IOException {
        PrintWriter out = httpServletResponse.getWriter();
        out.println("Inside RunAdminCommandsServlet...");
        out.println("CommandRunner = " + cr);
        if (cr != null) {
            CommandResult result = cr.run("create-jdbc-connection-pool",
                    "--datasourceclassname=org.apache.derby.jdbc.ClientDataSource",
                    "--restype=javax.sql.XADataSource",
                    "--property=portNumber=1527:password=APP:user=APP:serverName=localhost:databaseName=sun-appserv-samples:connectionAttributes=create\\=true",
                    "sample_derby_pool");
            out.println("Ran create-jdbc-connection-pool command. Output = [ " +
                    result.getOutput() + "]");
            result = cr.run("version");
            out.println("Ran version command. Output = [" + result.getOutput() + "]");
        }
        out.flush();
        out.close();
    }
}

