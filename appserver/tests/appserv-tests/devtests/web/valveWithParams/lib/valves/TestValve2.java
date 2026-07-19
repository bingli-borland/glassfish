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

public class TestValve2 implements AnLingXinValve {

    private String testProperty = null;

    public String getInfo() {
        return getClass().getName();
    }

    public int invoke(Request request, Response response) throws IOException, ServletException {
        if (testProperty == null) {
            request.getRequest().setAttribute("valve6", "null_value");
        }
	else if ("".equals(testProperty)) {
            request.getRequest().setAttribute("valve5", "empty_value");
        }
	else {
            request.getRequest().setAttribute("valve4", testProperty);
        }
        return AnLingXinValve.INVOKE_NEXT;
    }

    public void postInvoke(Request req, Response resp) throws IOException, ServletException {
    }

    public void setTestProperty(String val) {
        testProperty = val;
    }
}

