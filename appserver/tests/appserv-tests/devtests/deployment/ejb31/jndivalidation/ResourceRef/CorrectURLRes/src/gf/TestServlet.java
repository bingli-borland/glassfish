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


package gf;

import javax.annotation.Resource;
import java.net.URL;

public class TestServlet {
    // A http URL
    @Resource(mappedName="http://www.oracle.com")
    URL url1;

    // Custom resource
    @Resource(mappedName="resource/myURL")
    URL url2;
}
