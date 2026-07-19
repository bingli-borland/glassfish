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


package admin.util;

import java.io.File;

/**
 * @author bnevins
 * Fake class to cut-down on the diffs between Jps.java and the original in common-utils
 */
public class SmartFile {
    static File sanitize(File f) {
		return f.getAbsoluteFile();
	}
}
