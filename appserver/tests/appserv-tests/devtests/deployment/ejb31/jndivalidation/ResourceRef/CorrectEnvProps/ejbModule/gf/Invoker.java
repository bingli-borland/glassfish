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
import javax.ejb.Stateless;

@Stateless
public class Invoker {
    @Resource(mappedName="java:global/forejb")
    String str1;

    @Resource(mappedName="java:app/env/appLevelValue1")
    Integer val1;
}
