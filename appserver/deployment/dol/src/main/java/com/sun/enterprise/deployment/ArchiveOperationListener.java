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


package com.sun.enterprise.deployment;

import java.util.Hashtable;
import java.util.Vector;

public interface ArchiveOperationListener {

    /* called when Archivist has added the specified (entry,file) pairs */
    public void addArchiveEntries(Object source, Hashtable entries);

    /* called when Archivist has remove the specified entries */
    public void removeArchiveEntries(Object source, Vector entries);

}
