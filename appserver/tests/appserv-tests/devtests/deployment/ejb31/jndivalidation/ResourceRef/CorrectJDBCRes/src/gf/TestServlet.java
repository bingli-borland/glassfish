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
    // direct lookup
    @Resource(mappedName="jdbc/__default")
    DataSource dataSource1;

    // default data source lookup
    @Resource
    DataSource dataSource2;

    // lookup through definition in the DD
    @Resource(mappedName="java:comp/env/jdbc/MyDS")
    DataSource dataSource3;
}
