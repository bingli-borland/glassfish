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
 * Setup the outside world for Monitoring Dev Tests
 * @author Byron Nevins
 */
public class Setup extends MonTest {
    @Override
    void runTests(TestDriver driver) {
        setDriver(driver);
        report(true, "Setup here!!!");
        createDomain();
        startDomain();
        setupJvmMemory();
        report(asadmin("stop-domain", DOMAIN_NAME), "stop-with-new-jvm-memory");
        startDomain();
        test13723();
        createCluster();
        createInstances();
        startInstances();
    }

    /**
     * The test is here - not in Jira.java because we can NOT have any instances
     * running for this test to work.
     * list -m "*" did not work
     * list -m "server.*" was needed
     */
    private void test13723() {
        final String prepend = "test13723::";

        // before the fix server.jvm would NOT be in there
        report(!checkForString(asadminWithOutput("list", "-m", STAR), "server.jvm"),
                prepend + "just star");
        report(!checkForString(asadminWithOutput("list", "-m", SERVERDOTSTAR), "server.jvm"),
                prepend + "server dot star");

        report(asadmin("enable-monitoring", "--modules", "jvm=HIGH"), prepend + "enable-mon");
        report(checkForString(asadminWithOutput("list", "-m", STAR), "server.jvm"),
                prepend + "just star");
        report(checkForString(asadminWithOutput("list", "-m", SERVERDOTSTAR), "server.jvm"),
                prepend + "server dot star");

        // return to original state!
        report(asadmin("enable-monitoring", "--modules", "jvm=OFF"), prepend + "disable-mon");
        report(!checkForString(asadminWithOutput("list", "-m", STAR), "server.jvm"),
                prepend + "just star");
        report(!checkForString(asadminWithOutput("list", "-m", SERVERDOTSTAR), "server.jvm"),
                prepend + "server dot star");
    }
}
