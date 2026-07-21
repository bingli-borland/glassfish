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


package com.sun.enterprise.admin.servermgmt.cli;

import com.sun.enterprise.admin.launcher.AstraLauncherException;
import com.sun.enterprise.admin.launcher.AstraLauncherFactory;
import com.sun.enterprise.universal.xml.MiniXmlParserException;
import java.util.List;
import com.astra.enterprise.api.admin.RuntimeType;

/**
 * @author bnevins
 */
public interface StartServerCommand {

    /**
  * @return the type of "this" server
  */
    RuntimeType getType();

    /**
     * Create a launcher for the whatever type of server "we" are.
     */
    void createLauncher() throws AstraLauncherException, MiniXmlParserException;
    List<String> getLauncherArgs();
}
