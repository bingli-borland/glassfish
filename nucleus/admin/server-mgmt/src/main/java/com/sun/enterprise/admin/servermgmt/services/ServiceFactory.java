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


package com.sun.enterprise.admin.servermgmt.services;

import com.sun.enterprise.util.io.ServerDirs;

public final class ServiceFactory {
    
    public static final Service getService(ServerDirs dirs, AppserverServiceType type) {

        if(Constants.LINUX_HACK)
            return new LinuxService(dirs, type);
        // the order matters!
        //if(UbuntuService.apropos())
            //return new UbuntuService(dirs, type);
        if(LinuxService.apropos())
            return new LinuxService(dirs, type);
        if(SMFService.apropos())
            return new SMFService(dirs, type);
        if(WindowsService.apropos())
            return new WindowsService(dirs, type);
        if(LinuxService.apropos())
            return new LinuxService(dirs, type);
        throw new RuntimeException(Strings.get("noSuitableServiceImplementation"));
    }



}
