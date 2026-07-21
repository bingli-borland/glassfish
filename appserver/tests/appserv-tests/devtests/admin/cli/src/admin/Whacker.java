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

import admin.util.ProcessUtils;


/*
 * @author Byron Nevins
 */
public class Whacker extends AdminBaseDevTest {
    public static void main(String[] args) {
		ProcessUtils.killJvm("ASMain");
		ProcessUtils.killJvm("AsadminMain");
		ProcessUtils.killJvm("DerbyControl");
		ProcessUtils.killJvm("admin-cli.jar");
		ProcessUtils.killJvm("derbyrun.jar");
		ProcessUtils.killJvm("astra.jar");
		new Whacker().report("Killed old JVMs", true);
    }

    @Override
    public String getTestName() {
        return "Old JVM Whacker";
    }

    @Override
    protected String getTestDescription() {
        return "Whack old JVMs that were left running.";
    }

}
