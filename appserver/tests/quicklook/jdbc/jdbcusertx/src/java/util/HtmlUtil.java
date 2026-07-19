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


package myapp.util;

import java.io.PrintWriter;

/**
 *
 * @author jagadish
 */
public class HtmlUtil {

        public static void printException(Throwable e, PrintWriter out) {
        StackTraceElement elements[] = e.getStackTrace();
        out.println("Following exception occurred :<br>");
        out.println(e.getMessage() + "<br>");
        for (StackTraceElement element : elements) {
            out.println(element.toString() + "<br>");
        }
    }
        public static void printHR(PrintWriter out){
            out.println("<hr>");
        }

}
