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

public class TestServlet {
    @Resource(name="integer", mappedName="java:comp/env/myValue1")
    Integer val1;

    @Resource(mappedName="java:comp/env/myValue2")
    Integer val2;

    @Resource(mappedName="java:app/env/appLevelValue1")
    Integer val3;

    @Resource(mappedName="java:comp/env/integer")
    Integer val4;
}
