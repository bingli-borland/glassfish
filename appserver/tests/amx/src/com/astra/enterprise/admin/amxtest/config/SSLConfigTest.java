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
* $Header: /cvs/glassfish/admin/mbeanapi-impl/tests/com.astra.enterprise.admin.amxtest/config/SSLConfigTest.java,v 1.5 2007/05/05 05:23:55 tcfujii Exp $
* $Revision: 1.5 $
* $Date: 2007/05/05 05:23:55 $
*/

package com.astra.enterprise.admin.amxtest.config;

import com.sun.appserv.management.base.QueryMgr;
import com.sun.appserv.management.base.Util;
import com.sun.appserv.management.base.XTypes;
import com.sun.appserv.management.config.SSLConfig;
import com.astra.enterprise.admin.amxtest.AMXTestBase;

import java.util.Iterator;
import java.util.Set;


/**
 */
public final class SSLConfigTest
        extends AMXTestBase {
    public SSLConfigTest() {
    }

    public void
    testGetAttrs() {
        final QueryMgr queryMgr = getQueryMgr();

        final String props = Util.makeJ2EETypeProp(XTypes.SSL_CONFIG);
        final Set sslConfigs = queryMgr.queryPropsSet(props);
        final Iterator iter = sslConfigs.iterator();
        while (iter.hasNext()) {
            final SSLConfig ssl = (SSLConfig) iter.next();

            ssl.getCertNickname();
            ssl.getClientAuthEnabled();

            ssl.getSSL2Enabled();
            ssl.getSSL2Ciphers();

            ssl.getSSL3Enabled();
            ssl.getSSL3TLSCiphers();

            ssl.getTLSEnabled();

            ssl.getTLSRollbackEnabled();
        }
    }

}


