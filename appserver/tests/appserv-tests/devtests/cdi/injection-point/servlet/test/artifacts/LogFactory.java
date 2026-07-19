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


package test.artifacts;

import java.util.logging.Logger;

import javax.enterprise.inject.Produces;
import javax.enterprise.inject.spi.InjectionPoint;

public class LogFactory {
    @Produces Logger createLogger(InjectionPoint ip){
        String name=ip.getMember().getDeclaringClass().getName();
        System.out.println("Logger for:"+ name);
        System.out.println("Logger:" + Logger.getLogger(name));
        return Logger.getLogger(name);
    }

}
