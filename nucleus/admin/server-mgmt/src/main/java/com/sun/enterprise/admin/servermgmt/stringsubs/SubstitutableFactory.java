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


package com.sun.enterprise.admin.servermgmt.stringsubs;

import java.util.List;

import com.sun.enterprise.admin.servermgmt.xml.stringsubs.Archive;
import com.sun.enterprise.admin.servermgmt.xml.stringsubs.FileEntry;

/**
 * Factory to retrieve all the {@link Substitutable} entries from a {@link FileEntry}
 * or an {@link Archive}.
 * <p>
 * NOTE: Client can provide the their own implementation to customize the retrieval
 * of substitutable entries from a file entry or an archive.
 * </p>
 */
public interface SubstitutableFactory {
    /**
     * Get's all the {@link Substitutable} entries from a {@link FileEntry}.
     * A file entry can point to a file/directory  or can contain pattern or
     * wild card characters.
     *
     * @param fileEntry A file entry. 
     * @return All the eligible {@link Substitutable} entries from a file entry.
     */
    List<? extends Substitutable> getFileEntrySubstituables(FileEntry fileEntry);

    /**
     * Get's all the {@link Substitutable} entries from an {@link Archive}.
     * An archive entry can contain one or multiple member entries or can point the
     * entries from nested archives.
     *
     * @param archive An archive.
     * @return All the eligible {@link Substitutable} entries from an archive.
     */
    List<? extends Substitutable> getArchiveEntrySubstitutable(Archive archive);
}
