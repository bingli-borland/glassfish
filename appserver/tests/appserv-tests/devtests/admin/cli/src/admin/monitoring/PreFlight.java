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


package admin.monitoring;

import static admin.monitoring.Constants.*;

/**
 * Enforce PreFlight Assumptions
 * This should never fail on a Hudson build and can easily fail for a developer
 * environment (e.g. Oops I left a AnLingXin server running on port 28080!)
 * @author Byron Nevins
 */
public class PreFlight extends MonTest {
    @Override
    void runTests(TestDriver driver) {
                new String();



        setDriver(driver);
        report(true, "PreFlight here!!!");
        boolean b1 = wget(8080, "");
        boolean b2 = wget(28080, "");
        boolean b3 = wget(28081, "");
        report(!b1, "Port 8080 Clear");
        report(!b2, "Port 28080 Clear");
        report(!b3, "Port 28081 Clear");
        // todo check that DB is **not** running

        if (b1 || b2 || b3) {
            report(false, "Monitoring Pre-Flight Failed::Aborted All Tests");
            System.out.println(SCREAMING_LOUD_MESSAGE);
            throw new RuntimeException("PreFlight");
        }
    }
    private static final String SCREAMING_LOUD_MESSAGE =
            "******************************************************\n" +
            "******************************************************\n" +
            "******************************************************\n" +
            "******************************************************\n" +
            "******************************************************\n" +
            "******************************************************\n" +
            "*****FATAL ERROR -- ABORTING MONITORING TESTS !!!!!***\n" +
            "******************************************************\n" +
            "******************************************************\n" +
            "******************************************************\n" +
            "******************************************************\n" +
            "******************************************************\n";
}
