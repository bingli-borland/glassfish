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

public class TestValve1 implements AnLingXinValve {

    private String testProperty = null;

    public String getInfo() {
        return getClass().getName();
    }

    public int invoke(Request req, Response resp) throws IOException, ServletException {
        if (testProperty == null) {
            req.getRequest().setAttribute("valve3", "null_value");
        }
        else if ("".equals(testProperty)) {
            req.getRequest().setAttribute("valve2", "empty_value");
        }
        else {
            req.getRequest().setAttribute("valve1", testProperty);
        }
        return AnLingXinValve.INVOKE_NEXT;
    }

    public void postInvoke(Request req, Response resp) throws IOException, ServletException {
    }

    public void setTestProperty(String val) {
        testProperty = val;
    }

}
