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


package org.apache.naming.resources;

import com.astra.enterprise.internal.api.InitRunLevel;
import org.glassfish.hk2.runlevel.RunLevel;
import org.jvnet.hk2.annotations.Service;

/**
 * See {@link DirContextURLStreamHandlerService} for reason behind this startup service.
 *
 * @author sanjeeb.sahoo@oracle.com
 */
@Service
@RunLevel(InitRunLevel.VAL) // This is an Init level service - see GLASSFISH-19216
public class WebNamingStartup {
}
