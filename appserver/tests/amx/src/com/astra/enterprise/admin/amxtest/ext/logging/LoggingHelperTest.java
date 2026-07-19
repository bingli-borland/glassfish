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
import com.sun.appserv.management.ext.logging.LogModuleNames;
import com.sun.appserv.management.ext.logging.LogQueryResult;
import com.sun.appserv.management.ext.logging.Logging;
import static com.sun.appserv.management.ext.logging.Logging.LOWEST_SUPPORTED_QUERY_LEVEL;
import static com.sun.appserv.management.ext.logging.Logging.SERVER_KEY;
import com.sun.appserv.management.helper.LoggingHelper;
import com.astra.enterprise.admin.amxtest.AMXTestBase;

import java.util.Set;


/**
 Test the LoggingHelper.
 */
public final class LoggingHelperTest
        extends AMXTestBase {
    public LoggingHelperTest() {
    }

    final Set<Logging>
    getAllLogging() {
        return getQueryMgr().queryJ2EETypeSet(XTypes.LOGGING);
    }

    public LoggingHelper
    createHelper(final Logging logging) {
        return new LoggingHelper(logging);
    }


    private void
    validateResult(final LogQueryResult result) {
        assert (result != null);
        assert (result.getFieldNames() != null);
        assert (result.getEntries() != null);
    }

    public void
    testQueryServerLogSingle() {
        final Set<Logging> loggings = getAllLogging();

        for (final Logging logging : loggings) {
            final LoggingHelper helper = createHelper(logging);
            final LogQueryResult result =
                    helper.queryServerLog(LOWEST_SUPPORTED_QUERY_LEVEL, "EJB");
            validateResult(result);
        }
    }


    public void
    testQueryServerLogLevelAndModules() {
        final Set<Logging> loggings = getAllLogging();

        for (final Logging logging : loggings) {
            final LoggingHelper helper = createHelper(logging);

            final LogQueryResult result =
                    helper.queryServerLog(LOWEST_SUPPORTED_QUERY_LEVEL,
                                          LogModuleNames.ALL_NAMES);
            validateResult(result);
        }
    }


    public void
    testQueryServerLogLevel() {
        final Set<Logging> loggings = getAllLogging();

        for (final Logging logging : loggings) {
            final LoggingHelper helper = createHelper(logging);

            final LogQueryResult result =
                    helper.queryServerLog(LOWEST_SUPPORTED_QUERY_LEVEL);
            validateResult(result);
        }
    }


    public void
    testQueryAllCurrent() {
        final Set<Logging> loggings = getAllLogging();

        for (final Logging logging : loggings) {
            final LoggingHelper helper = createHelper(logging);

            final LogQueryResult result = helper.queryAllCurrent();
            validateResult(result);
        }
    }


    private static final int HOUR_MILLIS = 60 * 60 * 1000;

    public void
    testQueryServerLogRecent() {
        final Set<Logging> loggings = getAllLogging();

        for (final Logging logging : loggings) {
            final LoggingHelper helper = createHelper(logging);

            final LogQueryResult result =
                    helper.queryServerLogRecent(HOUR_MILLIS);
            validateResult(result);
        }
    }


    public void
    testQueryServerLogRecentWithModules() {
        final Set<Logging> loggings = getAllLogging();

        for (final Logging logging : loggings) {
            final LoggingHelper helper = createHelper(logging);

            final LogQueryResult result =
                    helper.queryServerLogRecent(
                            HOUR_MILLIS, LogModuleNames.ALL_NAMES);
            validateResult(result);
        }
    }


    public void
    testQueryAllInFile() {
        final Set<Logging> loggings = getAllLogging();

        for (final Logging logging : loggings) {
            final LoggingHelper helper = createHelper(logging);

            final String[] names = logging.getLogFileNames(SERVER_KEY);
            for (final String name : names) {
                final LogQueryResult result = helper.queryAllInFile(name);
                validateResult(result);
            }
        }
    }

    public void
    testQueryAll() {
        final Set<Logging> loggings = getAllLogging();

        for (final Logging logging : loggings) {
            final LoggingHelper helper = createHelper(logging);

            final LogQueryResult[] results = helper.queryAll();
            for (final LogQueryResult result : results) {
                validateResult(result);
            }
        }
    }


}





















