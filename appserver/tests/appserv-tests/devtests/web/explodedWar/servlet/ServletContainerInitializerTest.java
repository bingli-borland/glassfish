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

import java.util.*;
import javax.servlet.*;
import javax.servlet.annotation.*;

@HandlesTypes(WebServlet.class)
public class ServletContainerInitializerTest implements ServletContainerInitializer {
    public ServletContainerInitializerTest() {
        System.out.println("SCI constr");
    }

    public void onStartup(Set<Class<?>> c, ServletContext ctx) {
        System.out.println("SCI onStartup");
        ctx.setAttribute("SCInit", "SCInit-OK");
    }
}



