/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package gf;

import javax.annotation.Resource;
import javax.sql.DataSource;

public class TestServletApp1 {
    // define a resource in global scope to be looked up in another application.
    @Resource(name="java:global/env/app1DS")
    DataSource dataSource1;
}
