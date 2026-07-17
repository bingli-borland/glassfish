/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.sun.enterprise.admin.servermgmt.cli;

import com.sun.enterprise.admin.launcher.GFLauncherException;
import com.sun.enterprise.admin.launcher.GFLauncherFactory;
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
    void createLauncher() throws GFLauncherException, MiniXmlParserException;
    List<String> getLauncherArgs();
}
