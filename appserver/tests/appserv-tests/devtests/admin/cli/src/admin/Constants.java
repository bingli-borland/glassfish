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


package admin;

import java.io.File;

/**
 *
 * @author Byron Nevins
 */
public class Constants {
    public static final String pFile = System.getenv("APS_HOME") +
             File.separator + "config" + File.separator + "adminpassword.txt";
    public static final String tmpFile = System.getenv("APS_HOME") +
            File.separator + "config" + File.separator + "adminpassword.tmp";
    // if you set this the tests will bail after one failure.  sysprop OR env var
    public static final String FAIL_FAST = "AS_TESTS_FAIL_FAST";
    static File ERRORS_WERE_REPORTED_FILE = new File("errors.txt");
}
