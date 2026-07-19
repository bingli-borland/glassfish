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


package com.sun.enterprise.admin.servermgmt.stringsubs.impl;

import java.io.Reader;
import java.io.Writer;

import com.sun.enterprise.admin.servermgmt.stringsubs.Substitutable;
import com.sun.enterprise.admin.servermgmt.xml.stringsubs.MemberEntry;

/**
 * Creates {@link Reader} and {@link Writer} for the {@link MemberEntry} of an archive,
 * that has to undergo string substitution.
 */
public interface ArchiveMember extends Substitutable
{
    /**
     * Gets the {@link ArchiveEntryWrapper} of the member entry.
     *
     * @return The parental archive wrapper of the entry.
     */
    ArchiveEntryWrapper getParent();
}
