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


package com.astra.enterprise.admin.amxtest.ext.logging;

import com.sun.appserv.management.base.XTypes;
import com.sun.appserv.management.ext.logging.LogQueryResult;
import com.sun.appserv.management.ext.logging.Logging;
import com.sun.appserv.management.helper.StatefulLoggingHelper;
import com.astra.enterprise.admin.amxtest.AMXTestBase;

import java.util.Set;


/**
 Test the StatefulLoggingHelper.
 */
public final class StatefulLoggingHelperTest
        extends AMXTestBase {
    public StatefulLoggingHelperTest() {
    }

    final Set<Logging>
    getAllLogging() {
        return getQueryMgr().queryJ2EETypeSet(XTypes.LOGGING);
    }

    public StatefulLoggingHelper
    createHelper(final Logging logging) {
        return new StatefulLoggingHelper(logging);
    }

    public void
    testCreate() {
        final Set<Logging> loggings = getAllLogging();

        for (final Logging logging : loggings) {
            assert (createHelper(logging) != null);
        }
    }

    private void
    validateResult(final LogQueryResult result) {
        assert (result != null);
        assert (result.getFieldNames() != null);
        assert (result.getEntries() != null);
    }


    public void
    testQuery() {
        final long start = now();

        final Set<Logging> loggings = getAllLogging();

        for (final Logging logging : loggings) {
            assert (logging != null);
            final StatefulLoggingHelper helper = createHelper(logging);

            final LogQueryResult result = helper.query();
            validateResult(result);
        }

        printElapsed("testQuery", start);
    }

}





















