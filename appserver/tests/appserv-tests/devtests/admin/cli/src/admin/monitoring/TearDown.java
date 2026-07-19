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
 * Make everything look EXACTLY as it was before the monitoring tests...
 * @author Byron Nevins
 */
public class TearDown  extends MonTest {
    @Override
    void runTests(TestDriver driver) {
        setDriver(driver);
        report(true, "TearDown here!!!");
        deleteInstances();
        deleteDomain();
    }
}
