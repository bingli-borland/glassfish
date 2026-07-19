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


package com.sun.appserv.server.util;

import javax.inject.Singleton;

import com.astra.enterprise.api.VersionInfo;
import org.jvnet.hk2.annotations.Service;

@Service
@Singleton
public class VersionInfoImpl implements VersionInfo {

    @Override
    public String getAbbreviatedProductName() {
        return Version.getAbbrevProductName();
    }

    @Override
    public String getVersionPrefix() {
        return Version.getVersionPrefix();
    }

    @Override
    public String getMajorVersion() {
        return Version.getMajorVersion();
    }

    @Override
    public String getMinorVersion() {
        return Version.getMinorVersion();
    }

}
