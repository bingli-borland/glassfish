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


package com.sun.enterprise.web.deploy;

import org.apache.catalina.deploy.ErrorPage;
import org.apache.catalina.util.RequestUtil;
import com.astra.enterprise.web.deployment.descriptor.ErrorPageDescriptor;

/**
 * Decorator of class <code>org.apache.catalina.deploy.ErrorPage</code>
 *
 * @author Jean-Francois Arcand
 */

public class ErrorPageDecorator extends ErrorPage {

    private ErrorPageDescriptor decoree;
    
    private String location;
    
    public ErrorPageDecorator(ErrorPageDescriptor decoree){
        this.decoree = decoree;
        if (decoree.getErrorCode() > 0) {
            setErrorCode(decoree.getErrorCode());
        } else if (decoree.getExceptionType() != null &&
                !"".equals(decoree.getExceptionType())) {
            setExceptionType(decoree.getExceptionType());
        }

        setLocation(RequestUtil.urlDecode(decoree.getLocation()));
    }
}
