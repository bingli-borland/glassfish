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

import java.util.Set;
import javax.servlet.*;

public class MyServletContainerInitializer
        implements ServletContainerInitializer {

    public void onStartup(Set<Class<?>> c, ServletContext ctx) {
        ctx.addListener("test.MyServletContextListener");
    }
}
