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

import java.util.List;

import com.sun.enterprise.admin.servermgmt.stringsubs.Substitutable;
import com.sun.enterprise.admin.servermgmt.xml.stringsubs.Archive;
import com.sun.enterprise.admin.servermgmt.xml.stringsubs.Group;

/**
 * Wraps the processing of an {@link Archive} of a {@link Group}.
 */
public interface ArchiveEntryWrapper {
    /**
     * Get's the parent archive wrapper applicable only for the nested archive.
     *
     * @return Reference to the parent archive or <code>null</code>
     *  if no parent archive found.
     */
    ArchiveEntryWrapper getParentArchive();

    /**
     * Get's all the substitutable entries from an archive. List also includes the 
     * {@link Substitutable} entries from the nested archive.
     *
     * @return All the archive entries that has to undergo string substitution. 
     */
    List<? extends ArchiveMember> getSubstitutables();

    /**
     * An {@link ArchiveMember} call this method to notify the successful completion
     * of string substitution.
     */
    void notifyCompletion();
}
