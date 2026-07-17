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

public class TestServletApp2 {
    // lookup a resource defined in an already deployed application
    @Resource(mappedName="java:global/env/app1DS")
    DataSource ds;
}
