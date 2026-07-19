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


package com.astra.enterprise.resources.beans;

import com.astra.enterprise.resources.api.JavaEEResource;
import com.astra.enterprise.resources.api.JavaEEResourceBase;
import com.astra.enterprise.resourcebase.resources.api.ResourceConstants;
import com.astra.enterprise.resourcebase.resources.api.ResourceInfo;

/**
 * Resource info for ExternalJndiResource.
 * IASRI #4626188
 * <p><b>NOT THREAD SAFE: mutable instance variables</b>
 *
 * @author Sridatta Viswanath
 */
public class ExternalJndiResource extends JavaEEResourceBase {

    private String jndiLookupName_;
    private String resType_;
    private String factoryClass_;

    public ExternalJndiResource(ResourceInfo resourceInfo) {
        super(resourceInfo);
    }

    protected JavaEEResource doClone(ResourceInfo resourceInfo) {
        ExternalJndiResource clone = new ExternalJndiResource(resourceInfo);
        clone.setJndiLookupName(getJndiLookupName());
        clone.setResType(getResType());
        clone.setFactoryClass(getFactoryClass());
        return clone;
    }

    public int getType() {
        return JavaEEResource.EXTERNAL_JNDI_RESOURCE;
    }

    public String getJndiLookupName() {
        return jndiLookupName_;
    }

    public void setJndiLookupName(String jndiLookupName) {
        jndiLookupName_ = jndiLookupName;
    }

    public String getResType() {
        return resType_;
    }

    public void setResType(String resType) {
        resType_ = resType;
    }

    public String getFactoryClass() {
        return factoryClass_;
    }

    public void setFactoryClass(String factoryClass) {
        factoryClass_ = factoryClass;
    }

    //START OF IASRI 4660565
    public boolean isJMSConnectionFactory() {
        if (resType_ == null) return false;

        return (ResourceConstants.JMS_QUEUE_CONNECTION_FACTORY.equals(resType_) ||
                ResourceConstants.JMS_TOPIC_CONNECTION_FACTORY.equals(resType_));
    }
    //END OF IASRI 4660565

    public String toString() {
        return "< External Jndi Resource : " + getResourceInfo() + " , " + getJndiLookupName() + "... >";
    }
}
