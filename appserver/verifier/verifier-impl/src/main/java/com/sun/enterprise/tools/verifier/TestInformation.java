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


/*
 * TestInformation.java
 *
 * Created on December 4, 2000, 4:29 PM
 */

package com.sun.enterprise.tools.verifier;

/**
 * Holds information about a particular test like the name of the class
 * implementing the test or the version of the spec it applies to
 *
 * @author Jerom Dochez
 */
public class TestInformation extends Object {

    private String className = null;
    private String minimumVersion = null;
    private String maximumVersion = null;

    /**
     * @return the className implementing the test
     */
    public String getClassName() {
        return className;
    }

    /*
     * set the class name implementing the test
     * 
     * @param className is the class name
     */
    public void setClassName(String className) {
        this.className = className;
    }

    /**
     * @return the minimum version of the spec this test applies to
     */
    public String getMinimumVersion() {
        return minimumVersion;
    }

    /**
     * set the minimum version of the spec this test applies to
     *
     * @param minimumVersion is the version
     */
    public void setMinimumVersion(String minimumVersion) {
        this.minimumVersion = minimumVersion;
    }

    /**
     * @return maximumVersion the maximum version of the spec this test applies to
     */
    public String getMaximumVersion() {
        return maximumVersion;
    }

    /**
     * set the minimum version of the spec this test applies to
     *
     * @param maximumVersion is the version
     */
    public void setMaximumVersion(String maximumVersion) {
        this.maximumVersion = maximumVersion;
    }
}
