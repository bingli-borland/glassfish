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


package com.astra.enterprise.deployment.autodeploy;

import java.io.File;
/**
 *Interface defining a method for filtering out deployable compenets.</br>
 *
 * @author vikas
 */

public interface DirectoryScanner{
    
     public File[] getAllDeployableModules(File autodeployDir, boolean includeSubDir);
     public boolean hasNewDeployableEntity(File autodeployDir);
     public File[] getAllFilesForUndeployment(File autodeployDir, boolean includeSubdir);
     public void deployedEntity(File autodeployDir, File deployedEntity);
     public void undeployedEntity(File autodeployDir, File undeployedEntity);
    

}


