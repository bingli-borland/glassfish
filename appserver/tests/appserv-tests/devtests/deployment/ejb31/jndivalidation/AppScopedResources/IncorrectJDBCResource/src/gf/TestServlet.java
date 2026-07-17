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

public class TestServlet {
    @Resource(mappedName="java:app/jdbc/incorrect-jdbc-resource")
    DataSource dataSource;
}
