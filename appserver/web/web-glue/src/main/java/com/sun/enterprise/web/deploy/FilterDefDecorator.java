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

import com.sun.enterprise.deployment.web.InitializationParameter;
import com.sun.enterprise.deployment.web.ServletFilter;
import org.apache.catalina.deploy.FilterDef;

import java.util.Map;
import java.util.Vector;


/**
 * Decorator of class <code>org.apache.catalina.deploy.FilterDef</code>
 *
 * @author Jean-Francois Arcand
 */

public class FilterDefDecorator extends FilterDef {

    /**
     * The set of initialization parameters for this filter, keyed by
     * parameter name.
     */
    private Map parameters = null;
                                    
    private ServletFilter decoree;
    
    public FilterDefDecorator(ServletFilter decoree){
        this.decoree = decoree;
        Vector initParams = decoree.getInitializationParameters();
        InitializationParameter initParam; 
        for (int i=0; i < initParams.size(); i++){
           initParam = (InitializationParameter)initParams.get(i);
           addInitParameter( initParam.getName(),initParam.getValue() );
        }  
    }



    // ------------------------------------------------------------- Properties


    public String getDescription() {
        return decoree.getDescription();
    }

    public String getDisplayName() {
        return decoree.getDisplayName();
    }
  
    public String getFilterClassName() {
        String className = decoree.getClassName();
        if (null == className || className.isEmpty()) {
            return null;
        } else {
            return className;
        }
    }

    public void setFilterClassName(String filterClassName) {
        super.setFilterClassName(filterClassName);
        decoree.setClassName(filterClassName);
    }

    public String getFilterName() {
        return decoree.getName();
    }

    public String getLargeIcon() {
        return decoree.getLargeIconUri();
    }

    public String getSmallIcon() {
        return decoree.getSmallIconUri();
    }

    public boolean isAsyncSupported() {
        return decoree.isAsyncSupported();
    }   

}
