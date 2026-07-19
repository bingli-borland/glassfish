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

@ManagedBean("barmanagedbean")
public class BarManagedBean {
    // Inject one Managed bean into another
    @Resource FooManagedBean foo;
}
