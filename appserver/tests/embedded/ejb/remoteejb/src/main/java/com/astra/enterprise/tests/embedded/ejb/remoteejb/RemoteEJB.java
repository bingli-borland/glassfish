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


package com.astra.enterprise.tests.embedded.ejb.remoteejb;

import javax.ejb.Remote;
import javax.ejb.Stateless;

/**
 * @author bhavanishankar@java.net
 */
@Stateless
@Remote(RemoteEJBInf.class)
public class RemoteEJB {

    public String sayHi() {
        return "Hi Bhavani";
    }

}

