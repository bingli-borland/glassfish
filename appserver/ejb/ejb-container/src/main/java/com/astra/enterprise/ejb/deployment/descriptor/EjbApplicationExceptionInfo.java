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


package com.astra.enterprise.ejb.deployment.descriptor;

import java.io.Serializable;

/**
 * Contains information about an ejb application exception.
 */ 

public class EjbApplicationExceptionInfo implements Serializable 
{
    private String exceptionClassName;
    private boolean rollback;
    private boolean inherited = true;

    public void setExceptionClassName(String className) {
        exceptionClassName = className;
    }

    public String getExceptionClassName() {
        return exceptionClassName;
    }

    public boolean getRollback() {
        return rollback;
    }

    public void setRollback(boolean flag) {
        rollback = flag;
    }

    public void setInherited(boolean flag) {
        inherited = flag;
    }

    public boolean getInherited() {
        return inherited;
    }

    @Override
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("exception class name = " + exceptionClassName + "\t");
        sb.append("rollback = " + rollback);
        sb.append("inherited = " + inherited);
        return sb.toString();
    }
}

