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


package com.sun.enterprise.config.modularity.tests;

import com.sun.enterprise.config.modularity.ConfigBeanInstaller;
import com.sun.enterprise.config.modularity.annotation.CustomConfiguration;
import org.glassfish.hk2.runlevel.RunLevel;
import org.jvnet.hk2.annotations.Service;
import org.jvnet.hk2.config.ConfigBeanProxy;
import org.jvnet.hk2.config.Configured;

/**
 * @author Masoud Kalali
 */

@Configured
@CustomConfiguration(baseConfigurationFileName = "ranked-config-bean-one.xml")
public interface RankedConfigBeanNewConfigBringer extends ConfigBeanProxy {

@Service
@RunLevel(mode = RunLevel.RUNLEVEL_MODE_VALIDATING, value = 4)
public class RankedConfigBeanNewConfigBringerService extends ConfigBeanInstaller {

}
}
