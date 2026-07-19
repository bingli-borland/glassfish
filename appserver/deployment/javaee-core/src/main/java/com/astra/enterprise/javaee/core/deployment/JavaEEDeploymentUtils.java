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


package com.astra.enterprise.javaee.core.deployment;

import com.astra.enterprise.deployment.common.DeploymentUtils;
import org.glassfish.hk2.api.ServiceLocator;

import com.sun.enterprise.deployment.util.DOLUtils;
import com.astra.enterprise.api.deployment.archive.ReadableArchive;
import com.astra.enterprise.api.deployment.DeploymentContext;

/**
 * Deloyment utility class for JavaEE related things
 *
 */

public class JavaEEDeploymentUtils {

    /**
     * check whether the archive is a JavaEE archive
     * @param archive archive to be tested
     * @param habitat
     * @return whether the archive is a JavaEE archive
     */
    public static boolean isJavaEE(ReadableArchive archive, ServiceLocator habitat) {
        return isJavaEE(archive, null, habitat);
    }
    /**
     * check whether the archive is a JavaEE archive
     * @param archive archive to be tested
     * @param context deployment context
     * @param habitat
     * @return whether the archive is a JavaEE archive
     */
    public static boolean isJavaEE(ReadableArchive archive, DeploymentContext context, ServiceLocator habitat) {
        if (DeploymentUtils.isArchiveOfType(archive,DOLUtils.earType(), context, habitat) || DeploymentUtils.isArchiveOfType(archive, DOLUtils.warType(), context, habitat) || DeploymentUtils.isArchiveOfType(archive, DOLUtils.carType(), context, habitat) || DeploymentUtils.isArchiveOfType(archive, DOLUtils.rarType(), context, habitat) || DeploymentUtils.isArchiveOfType(archive, DOLUtils.ejbType(), context, habitat)) {
            return true;
        }
        return false;
    }
}
