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

import javax.annotation.*;
import javax.sql.DataSource;

@ManagedBean("foomanagedbean")
public class FooManagedBean {
    // Testing validation of resources injected inside a managed bean
    @Resource
    DataSource ds;
}
