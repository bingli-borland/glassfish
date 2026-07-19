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


package test.servlet;

import javax.annotation.Resource;
import javax.enterprise.inject.Produces;
import javax.sql.DataSource;

import test.beans.artifacts.TestDatabase;

public class DatabaseManager {
    @Produces 
    @TestDatabase
    @Resource(name = "jdbc/jdbc-dev-test-resource", 
            mappedName = "jdbc/jdbc-dev-test-resource")
    DataSource ds;

}
