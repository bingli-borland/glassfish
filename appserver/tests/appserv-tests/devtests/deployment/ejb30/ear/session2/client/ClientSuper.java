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


package com.sun.s1asdev.ejb.ejb30.hello.session2.client;

import javax.ejb.EJB;
import com.sun.s1asdev.ejb.ejb30.hello.session2.*;

public class ClientSuper {

    public static @EJB(beanName="SlessEJB") Sless superSless1;

}
