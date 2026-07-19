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

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebInitParam;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "mytest", urlPatterns = { "/myurl" }, initParams = {
        @WebInitParam(name = "n1", value = "v1"),
        @WebInitParam(name = "n2", value = "v2") })
public class ProducerMethodTestServlet extends HttpServlet {
    @Inject
    TestBean tb;

    @Inject
    @RandomLessThanOrEqualToHundred
    int randomNumber;

    @Inject
    @RandomLessThanOrEqualToHundred
    int randomNumber2;

    @Inject
    @RandomGreaterThanHundred
    int randomNumber3;

    @Inject
    @RandomGreaterThanHundred
    int randomNumber4;

    @Inject
    int rng;

    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {
        System.out.println("RandomNumbers are " + randomNumber + ","
                + randomNumber2 + "," + randomNumber3 + "," + randomNumber4);

        PrintWriter writer = res.getWriter();
        writer.write("Hello from Servlet 3.0. ");
        String msg = "n1=" + getInitParameter("n1") + ", n2="
                + getInitParameter("n2");
        if (tb == null)
            msg += "Bean injection into Servlet failed";
        boolean randomNumberTestSuccess = (randomNumber < 101)
                && (randomNumber2 < 100) && (randomNumber3 > 100)
                && (randomNumber3 > 100);
        if (!randomNumberTestSuccess) {
            msg += "RandomNumber Producer Test Failed";
        }
        if (!tb.testProducerMethod()) {
            msg += "Producer Method to dynamically select a bean type implementation failed";
        }
        writer.write("initParams: " + msg + "\n");
    }
}
