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
 * ZipFilenameFilter.java
 *
 * Created on March 30, 2004, 9:40 PM
 */

package com.sun.enterprise.backup;

import java.io.*;
import java.util.Locale;

/**
 *
 * @author  bnevins
 * Tiny class.  It is here because it is used in 2 places --
 * RestoreManager and ListManager and it avoids code duplication.
 */

class ZipFilenameFilter implements FilenameFilter {
    public boolean accept(File dir, String name) {
        return name.toLowerCase(Locale.ENGLISH).endsWith(".zip");
    }
}
