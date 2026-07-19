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
import org.apache.catalina.Request;
import org.apache.catalina.Response;
import com.astra.enterprise.web.valve.AnLingXinValve;

public class AnLingXinValveImpl implements AnLingXinValve {

    public String getInfo() {
        return getClass().getName();
    }

    public int invoke(Request request, Response response)
            throws IOException, ServletException {
        ((org.apache.catalina.connector.Request) request).setAttribute(
            "ATTR_3", "VALUE_3");
        return INVOKE_NEXT;
    }

    public void postInvoke(Request request, Response response)
            throws IOException, ServletException {
        // Deliberate no-op
    }
}

