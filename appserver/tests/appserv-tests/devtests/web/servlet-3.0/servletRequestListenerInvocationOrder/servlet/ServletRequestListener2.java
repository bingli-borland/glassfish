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


import javax.servlet.*;

public class ServletRequestListener2 implements ServletRequestListener {

    public void requestInitialized(ServletRequestEvent sre) {
        ServletRequest sr = sre.getServletRequest();
        if (sr.getAttribute("name_1") == null) {
            throw new IllegalStateException(
                "Missing request attribute during requestInitialized");
        }
        sr.setAttribute("name_2", "value_2");
    }

    public void requestDestroyed(ServletRequestEvent sre) {
        ServletRequest sr = sre.getServletRequest();
        if (sr.getAttribute("name_1") == null) {
            throw new IllegalStateException(
                "Missing request attribute during requestDestroyed");
        }
        sr.removeAttribute("name_2");
    }

}
