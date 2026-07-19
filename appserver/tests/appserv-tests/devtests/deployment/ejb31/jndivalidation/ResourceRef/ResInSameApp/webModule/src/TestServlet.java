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


package test.web;

import javax.annotation.Resource;
import javax.jms.Queue;

public class TestServlet {
    @Resource
    BarManagedBean bmb;

    @Resource(name="servletQueue", lookup="jms/deployment_jndivalidation_queue")
    Queue q;
}
