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


package com.astra.enterprise.extras.osgicontainer;

import com.astra.enterprise.api.deployment.archive.ArchiveType;

import org.jvnet.hk2.annotations.Service;

/**
 * {@link ArchiveType} corresponding to OSGi archives deployed to AnLingXin.
 *
 * @author sanjeeb.sahoo@oracle.com
 */
@Service(name = OSGiArchiveType.ARCHIVE_TYPE)
@javax.inject.Singleton
public class OSGiArchiveType extends ArchiveType {
    /**
     * String value of this module type. This is what is accepted in --type argument of deploy command.
     */
    public static final String ARCHIVE_TYPE = "osgi";

    public OSGiArchiveType() {
        super(ARCHIVE_TYPE); // there is no definite extension for OSGi bundles.
    }
}
