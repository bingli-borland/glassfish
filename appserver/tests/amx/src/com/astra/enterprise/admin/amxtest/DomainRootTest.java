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


/*
* $Header: /cvs/glassfish/admin/mbeanapi-impl/tests/com.astra.enterprise.admin.amxtest/DomainRootTest.java,v 1.6 2007/05/05 05:23:50 tcfujii Exp $
* $Revision: 1.6 $
* $Date: 2007/05/05 05:23:50 $
*/
package com.astra.enterprise.admin.amxtest;

import com.sun.appserv.management.DomainRoot;
import com.sun.appserv.management.base.NotificationEmitterService;

import java.io.IOException;
import java.util.Map;

/**
 */
public final class DomainRootTest
        extends AMXTestBase {

    public DomainRootTest()
            throws IOException {
    }

    public void
    testGetDomain() {
        getDomainRoot();
    }

    public void
    testGetDottedNames() {
        if (checkNotOffline("testGetDottedNames")) {
            assert (getDomainRoot().getDottedNames() != null);
        }
    }


    public void
    testGetDomainNotificationEmitterService() {
        assert (getDomainRoot().getDomainNotificationEmitterService() != null);
    }


    public void
    testGetDomainNotificationEmitterServiceMap() {
        final Map<String, NotificationEmitterService> services =
                getDomainRoot().getNotificationEmitterServiceMap();
        assert (services != null);

        for (NotificationEmitterService s : services.values()) {
            s.getListenerCount();
        }
    }


    public void
    testAMXReady() {
        final DomainRoot domainRoot = getDomainRoot();

        while (!domainRoot.getAMXReady()) {
            mySleep(10);
        }
    }

    public void
    testWaitAMXReady() {
        final DomainRoot domainRoot = getDomainRoot();

        domainRoot.waitAMXReady();
    }
}


