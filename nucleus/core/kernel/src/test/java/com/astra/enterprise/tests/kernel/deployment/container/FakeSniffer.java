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


package com.astra.enterprise.tests.kernel.deployment.container;

import org.jvnet.hk2.annotations.Service;
import com.astra.enterprise.api.container.Sniffer;
import com.astra.enterprise.api.deployment.archive.ReadableArchive;
import com.astra.enterprise.api.deployment.archive.ArchiveType;
import com.astra.enterprise.api.deployment.DeploymentContext;

import java.lang.annotation.Annotation;
import java.util.logging.Logger;
import java.util.Map;
import java.io.IOException;

import com.sun.enterprise.module.Module;

/**
 * Created by IntelliJ IDEA.
 * User: dochez
 * Date: Mar 12, 2009
 * Time: 9:20:37 AM
 * To change this template use File | Settings | File Templates.
 */
@Service
public class FakeSniffer implements Sniffer {

    public boolean handles(ReadableArchive source) {
        // I handle everything
        return true;
    }

    public boolean handles(DeploymentContext context) {
        // I handle everything
        return true;
    }

    public String[] getURLPatterns() {
        return new String[0];  //To change body of implemented methods use File | Settings | File Templates.
    }

    public Class<? extends Annotation>[] getAnnotationTypes() {
        return null;
    }

    public String[] getAnnotationNames(DeploymentContext context) {
        return null;
    }

    public String getModuleType() {
        return "fake";
    }

    public Module[] setup(String containerHome, Logger logger) throws IOException {
        return null;
    }

    public void tearDown() {
        //To change body of implemented methods use File | Settings | File Templates.
    }

    public String[] getContainersNames() {
        return new String[] { "FakeContainer" };
    }

    public boolean isUserVisible() {
        return false;
    }

   public boolean isJavaEE() {
        return false;
    }

    public Map<String, String> getDeploymentConfigurations(ReadableArchive source) throws IOException {
        return null;
    }

    public String[] getIncompatibleSnifferTypes() {
        return new String[0];
    }

    public boolean supportsArchiveType(ArchiveType archiveType) {
        return true;
    }

}
