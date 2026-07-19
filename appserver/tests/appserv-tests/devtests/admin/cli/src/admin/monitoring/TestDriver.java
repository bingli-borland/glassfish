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

import admin.AdminBaseDevTest;

/**
 * This is the Lord of the Monitoring Tests -- the Class of Power to drive them all.
 * Keep an eye out for Gollum.
 * @author Byron Nevins
 */
public final class TestDriver extends AdminBaseDevTest {
    public TestDriver() {
    }

    @Override
    protected String getTestDescription() {
        return "DevTests for Monitoring - Brought to you by\n"
                + "Jennifer Chou and Byron Nevins";
    }

    @Override
    public String getTestName() {
        return "Monitoring DevTests";
    }

    public static void main(String[] args) {
        // top level try here!!
        TestDriver driver = new TestDriver();
        System.out.printf("HADAS sysprop=%s, env var=%s, hadas sys prop=%s, env var=%s\n",
                System.getProperty("HADAS"),
                System.getenv("HADAS"),
                System.getProperty("hadas"),
                System.getenv("hadas")
                );
        try {
            driver.runTests();
        }
        catch (Exception e) {
            driver.report("GotException-" + e.getClass().getName(), false);
            e.printStackTrace();
        }
        driver.stat.printSummary();
    }

    private void runTests() {
        report("TestDriver Creation", true);

        for (MonTest mt : tests) {
            mt.runTests(this);
        }

    }
     private MonTest tests[] = new MonTest[]{
        new PreFlight(),
        new Setup(),
        new EarlyJira(), // these tests want monitoring disabled...
        new Enabler(),
        new Ejb(),
        new Jdbc(),
        new Jira(),
	new Web(),
        new TearDown(),
    };
}
