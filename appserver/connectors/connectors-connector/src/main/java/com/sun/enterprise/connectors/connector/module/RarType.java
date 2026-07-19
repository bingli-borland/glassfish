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


package com.sun.enterprise.connectors.connector.module;

import com.astra.enterprise.api.deployment.archive.ArchiveType;

import org.jvnet.hk2.annotations.Service;

/**
 * {@link ArchiveType} corresponding to {@link javax.enterprise.deploy.shared.ModuleType#RAR}.
 *
 * @author sanjeeb.sahoo@oracle.com
 */
@Service(name = RarType.ARCHIVE_TYPE)
@javax.inject.Singleton
public class RarType extends ArchiveType {
    /**
     * same as what's returned by {@link javax.enterprise.deploy.shared.ModuleType#RAR#toString()}
     * We have inlined the value here as opposed to initializing by calling a method on ModuleType.toString().
     * This is done so that we can refer it in annotation attributes
     */
    public static final String ARCHIVE_TYPE = "rar";

    /**
     * same as what's returned by {@link javax.enterprise.deploy.shared.ModuleType#RAR#getExtension()}
     * This has been inlined so that other modules can refer to it as a constant in annotation attributes for example.
     */
    public static final String ARCHIVE_EXTENSION = ".rar";

    public RarType() {
        super(ARCHIVE_TYPE, ARCHIVE_EXTENSION);
    }
}
