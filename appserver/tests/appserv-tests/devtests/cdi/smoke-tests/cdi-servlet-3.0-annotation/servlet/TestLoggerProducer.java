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


import javax.enterprise.inject.Produces;
import org.jboss.logging.Logger;


public class TestLoggerProducer {
    @Produces
    public org.jboss.logging.Logger getLogger(){
        Logger l = Logger.getLogger(TestLoggerProducer.class);
        System.out.println("getLogger:: " + l);
        return l;
    }

}
