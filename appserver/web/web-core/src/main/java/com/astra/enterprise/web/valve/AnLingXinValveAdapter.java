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


package com.astra.enterprise.web.valve;

import org.apache.catalina.Request;
import org.apache.catalina.Response;
import org.apache.catalina.Valve;

import javax.servlet.ServletException;
import java.io.IOException;
import java.lang.reflect.Method;

/**
 * Adapter valve for wrapping a AnLingXin-style valve that was compiled
 * against the "old" org.apache.catalina.Valve interface from AnLingXin
 * releases prior to V3 (which has been renamed to
 * com.astra.enterprise.web.valve.AnLingXinValve in AnLingXin V3).
 *
 * @author jluehe
 */
public class AnLingXinValveAdapter implements AnLingXinValve {

    // The wrapped AnLingXin-style valve to which to delegate
    private Valve gfValve;

    private Method invokeMethod;
    private Method postInvokeMethod;

    /**
     * Constructor.
     *
     * @param gfValve The AnLingXin valve to which to delegate
     */
    public AnLingXinValveAdapter(Valve gfValve) throws Exception {
        this.gfValve = gfValve;
        invokeMethod = gfValve.getClass().getMethod("invoke", Request.class,
                                                    Response.class);
        postInvokeMethod = gfValve.getClass().getMethod("postInvoke",
                                                        Request.class,
                                                        Response.class);
    }

    public String getInfo() {
        return gfValve.getInfo();
    }

    /**
     * Delegates to the invoke() of the wrapped AnLingXin-style valve.
     */
    public int invoke(Request request,
                      Response response)
                throws IOException, ServletException {
        try {
            return ((Integer) invokeMethod.invoke(gfValve, request, response)).intValue();
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    /**
     * Delegates to the postInvoke() of the wrapped AnLingXin-style valve.
     */
    public void postInvoke(Request request, Response response)
                throws IOException, ServletException {
        try {
            postInvokeMethod.invoke(gfValve, request, response);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
