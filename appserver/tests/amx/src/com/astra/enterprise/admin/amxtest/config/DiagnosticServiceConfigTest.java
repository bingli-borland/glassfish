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


package com.astra.enterprise.admin.amxtest.config;

import com.sun.appserv.management.config.ConfigConfig;
import com.sun.appserv.management.config.DiagnosticServiceConfig;
import com.astra.enterprise.admin.amxtest.AMXTestBase;

import java.util.logging.Level;

/**
 */
public final class DiagnosticServiceConfigTest
        extends AMXTestBase {
    public DiagnosticServiceConfigTest() {
    }

    public void
    testCreateRemove() {
        final ConfigConfig config = getConfigConfig();

        // set defaults
        String computeChecksum = "" + true;
        String captureInstallLog = "" + true;
        String captureSystemInfo = "" + true;
        String captureHADBInfo = "" + true;
        String captureAppDD = "" + true;
        String verifyConfig = "" + true;
        String minLogLevel = Level.INFO.toString();
        String maxLongEntries = "10000";

        DiagnosticServiceConfig ds = config.getDiagnosticServiceConfig();
        if (ds != null) {
            // remember current settings
            computeChecksum = ds.getComputeChecksum();
            captureInstallLog = ds.getCaptureInstallLog();
            captureSystemInfo = ds.getCaptureSystemInfo();
            captureHADBInfo = ds.getCaptureHADBInfo();
            captureAppDD = ds.getCaptureAppDD();
            verifyConfig = ds.getVerifyConfig();
            minLogLevel = ds.getMinLogLevel();
            maxLongEntries = ds.getMaxLogEntries();

            config.removeDiagnosticServiceConfig();
            ds = null;
        }

        ds = config.createDiagnosticServiceConfig();
        config.removeDiagnosticServiceConfig();
        ds = null;

        // re-create it so one stays around
        ds = config.createDiagnosticServiceConfig();
        ds.setComputeChecksum(computeChecksum);
        ds.setCaptureInstallLog(captureInstallLog);
        ds.setCaptureSystemInfo(captureSystemInfo);
        ds.setCaptureHADBInfo(captureHADBInfo);
        ds.setCaptureAppDD(captureAppDD);
        ds.setVerifyConfig(verifyConfig);
        ds.setMinLogLevel(minLogLevel);
        ds.setMaxLogEntries(maxLongEntries);
    }

}


