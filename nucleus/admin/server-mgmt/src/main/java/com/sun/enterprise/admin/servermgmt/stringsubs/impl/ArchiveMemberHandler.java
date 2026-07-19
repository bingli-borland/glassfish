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

import java.io.File;
import java.io.FileNotFoundException;
import java.io.Reader;
import java.io.Writer;

import com.sun.enterprise.admin.servermgmt.xml.stringsubs.MemberEntry;

/**
 * Handles the creation of {@link Reader} and {@link Writer} for a
 * {@link MemberEntry} of an archive.
 *
 * @see FileSubstitutionHandler
 */
public class ArchiveMemberHandler implements ArchiveMember
{
    // Reference to the parent archive wrapper.
    private ArchiveEntryWrapper _archiveWrapper;
    private FileSubstitutionHandler _handler;

    /**
     * Constructs the {@link ArchiveMemberHandler} for the given input file.
     *
     * @param file Member entry that has to undergo string substitution.
     * @param wrapper Parent archive of the input file.
     * @throws FileNotFoundException If file is not found.
     */
    public ArchiveMemberHandler(File file, ArchiveEntryWrapper wrapper)
            throws FileNotFoundException {
        _handler = file.length() > SubstitutionFileUtil.getInMemorySubstitutionFileSizeInBytes() ?
                new LargeFileSubstitutionHandler(file) : new SmallFileSubstitutionHandler(file);
        _archiveWrapper = wrapper;
    }

    @Override
    public void finish() {
        _handler.finish();
        getParent().notifyCompletion();
    }

    @Override
    public ArchiveEntryWrapper getParent() {
        return _archiveWrapper;
    }

    @Override
    public String getName() {
        return _handler.getName();
    }

    @Override
    public Reader getReader() {
        return _handler.getReader();
    }

    @Override
    public Writer getWriter() {
        return _handler.getWriter();
    }
}
