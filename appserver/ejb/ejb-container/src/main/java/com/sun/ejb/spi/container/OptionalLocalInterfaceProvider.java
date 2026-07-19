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


package com.sun.ejb.spi.container;

import java.lang.reflect.Proxy;

/**
 * Created by IntelliJ IDEA.
 * User: mk
 * Date: Apr 15, 2008
 * Time: 2:19:19 AM
 * To change this template use File | Settings | File Templates.
 */
public interface OptionalLocalInterfaceProvider {

    public void setOptionalLocalIntfProxy(Proxy proxy);

}
