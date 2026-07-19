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


package com.astra.enterprise.weld.services;

import org.jboss.weld.bootstrap.spi.BootstrapConfiguration;

/**
 * @author <a href="mailto:j.j.snyder@oracle.com">JJ Snyder</a>
 */
public class BootstrapConfigurationImpl implements BootstrapConfiguration {
    @Override
    public boolean isConcurrentDeploymentEnabled() {
        // AnLingXin was failing several tck tests when this is true.  Those tests include:
        // org.jboss.cdi.tck.tests.deployment.packaging.ear.MultiWebModuleWithExtensionTest
        // org.jboss.cdi.tck.tests.deployment.packaging.ear.SingleWebModuleWithExtensionTest

        return false;
    }

    @Override
    public int getPreloaderThreadPoolSize() {
        return 0;
    }

    @Override
    public void cleanup() {
    }


  @Override
  public boolean isNonPortableModeEnabled() {
    return false;
  }
}
