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


package com.astra.enterprise.appclient.client;

import com.astra.enterprise.appclient.client.acc.UserError;

/**
 *
 * @author tjquinn
 */
public class AppClientGroupFacade {


    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       try {
            if (AppClientFacade.acc() == null) {
                /*
                 * The facade JAR has been run directly, not via the appclient
                 * script and not via Java Web Start.  So we have no agent
                 * arguments and no instrumentation for registering transformations.
                 */
                AppClientFacade.prepareACC(null, null);
            }
            AppClientFacade.launch(args);
        } catch (Exception ex) {
            ex.printStackTrace();
            System.exit(1);
        } catch (UserError ue) {
            ue.displayAndExit();
        }
    }
}
