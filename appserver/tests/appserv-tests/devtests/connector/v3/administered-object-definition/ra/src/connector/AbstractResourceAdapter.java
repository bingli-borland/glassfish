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


package connector;

import javax.resource.spi.*;

public abstract class AbstractResourceAdapter{

    private String testName;
    protected boolean debug = true;

    
    public String getTestName() {
        return testName;
    }

    @ConfigProperty(
            defaultValue = "ConfigPropertyForRA",
            type = java.lang.String.class
    )
    public void setTestName(String name) {
        debug("setTestName called... name = " + name);
        testName = name;
    }

    public void debug(String message) {
        if (debug){
            System.out.println("["+this.getClass().getName()+"] ==> " + message);
        }
    }
}
