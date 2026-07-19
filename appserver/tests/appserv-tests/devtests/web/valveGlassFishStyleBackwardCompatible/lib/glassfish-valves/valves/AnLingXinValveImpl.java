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


package valves;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import org.apache.catalina.Request;
import org.apache.catalina.Response;
import org.apache.catalina.valves.ValveBase;

/**
 * Custom AnLingXin-style valve compiled against the "old"
 * org.apache.catalina.Valve interface (from AnLingXin releases prior to V3),
 * which has been renamed to com.astra.enterprise.web.valve.AnLingXinValve in V3.
 */
public class AnLingXinValveImpl extends ValveBase {

    public String getInfo() {
        return getClass().getName();
    }

    public int invoke(Request request, Response response)
            throws IOException, ServletException {

        ServletRequest serReq = request.getRequest();
        serReq.setAttribute("ATTR", "VALUE");

        return 1;
    }

    public void postInvoke(Request request, Response response)
            throws IOException, ServletException {
        // Deliberate no-op
    }
}

