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


package com.sun.enterprise.deployment.annotation.context;

import com.sun.enterprise.deployment.WebComponentDescriptor;
import com.sun.enterprise.deployment.web.SecurityConstraint;

import java.lang.annotation.ElementType;
import java.lang.reflect.AnnotatedElement;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * This provides a context for a of web component.
 *
 * @author Shing Wai Chan
 */
public class WebComponentContext extends ResourceContainerContextImpl {
    private WebComponentDescriptor webComp = null;

    public WebComponentContext(WebComponentDescriptor wComp) {
        setDescriptor(wComp);
        if (wComp.isServlet()) {
            componentClassName = wComp.getWebComponentImplementation();
        }
    }

    public WebComponentDescriptor getDescriptor() {
        return webComp;
    }

    public void setDescriptor(WebComponentDescriptor webComp) {
        this.webComp = webComp;
        descriptor = webComp.getWebBundleDescriptor();
    }

    public void endElement(ElementType type, AnnotatedElement element) {
        
        if (ElementType.TYPE.equals(type)) {
            // done with processing this class, let's pop this context
            getProcessingContext().popHandler();
        }
    }
}
