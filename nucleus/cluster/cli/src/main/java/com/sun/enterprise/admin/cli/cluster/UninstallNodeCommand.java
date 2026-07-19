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


package com.sun.enterprise.admin.cli.cluster;


import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.PerLookup;

/**
 * This class is needed for backwards compatibility.  uninstall-node will simply
 * run uninstall-node-ssh
 * @author Byron Nevins
 */
@Service(name = "uninstall-node")
@PerLookup
public class UninstallNodeCommand extends UninstallNodeSshCommand {
}
