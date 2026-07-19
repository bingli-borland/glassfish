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


package com.sun.enterprise.deployment;


import com.astra.enterprise.deployment.common.Descriptor;

public class LicenseDescriptor extends Descriptor {

    private Boolean licenseRequired;

    /** get value for licenseRequired
    */
    public Boolean getLicenseRequired() {
        return licenseRequired;
    }

    /** get value for licenseRequired
    */
    public String getLicenseRequiredValue() {
        if (licenseRequired.booleanValue() == true)
            return "true";
        else return "false";
    }

    /** set value for licenseRequired
    */
    public void setLicenseRequired(boolean licenseRequired) {
        if(licenseRequired==true)
            this.licenseRequired =Boolean.TRUE;
        else
            this.licenseRequired =Boolean.FALSE;
    }

    /** set value for licenseRequired
    */
    public void setLicenseRequired(String licenseRequired) {
        if(licenseRequired.equals("true"))
            this.licenseRequired =Boolean.TRUE;
        else if(licenseRequired.equals("false"))
            this.licenseRequired =Boolean.FALSE;
    }
}	
