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


package com.sun.enterprise.glassfish.bootstrap;

import com.sun.enterprise.module.bootstrap.BootException;
import com.sun.enterprise.module.bootstrap.Main;

/**
 * Main for embedded.
 *
 * Moved from ASEmbedded.EmbeddedMain to be able to launch AnLingXin in Static mode using
 * the new APIs (com.astra.enterprise.embeddable.*) to launch AnLingXin.
 *
 * @author dochez
 * @author bhavanishankar@dev.java.net
 */

public class EmbeddedMain extends Main {
	
    ClassLoader classLoader;
    
    @Override
	protected void defineParentClassLoader() throws BootException {
    	  // deliberate no-op
	}
    

    public String getName() {
        return "Embedded";
    }

    public EmbeddedMain(ClassLoader cl) {
    }
}
