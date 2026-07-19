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

import javax.ejb.Stateless;
import javax.annotation.Resource;
import javax.jms.QueueConnectionFactory;
import javax.jms.Queue;

@Stateless
public class Invoker {
    @Resource(name="jms/MyQueue")
    Queue queue1;

    @Resource(mappedName="java:comp/env/jms/MyQueue")
    Queue queue2;
}
