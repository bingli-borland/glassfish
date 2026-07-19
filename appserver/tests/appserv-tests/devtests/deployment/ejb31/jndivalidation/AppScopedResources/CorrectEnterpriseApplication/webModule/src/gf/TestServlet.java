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
import javax.sql.DataSource;

public class TestServlet {
    @Resource(mappedName="java:app/jdbc/test-global-jdbc-resource")
    DataSource dataSource1;

    @Resource(mappedName="java:module/jdbc/test-local-jdbc-resource")
    DataSource dataSource2;
}
