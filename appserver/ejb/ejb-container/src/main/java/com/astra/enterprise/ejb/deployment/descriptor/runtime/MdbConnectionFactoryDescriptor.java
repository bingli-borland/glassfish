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


package com.astra.enterprise.ejb.deployment.descriptor.runtime;

import com.sun.enterprise.deployment.ResourcePrincipal;
import com.astra.enterprise.deployment.common.Descriptor;


/** iAS specific DD Element (see the ias-ejb-jar_2_0.dtd for this element)
 * @author Ludo
 * @since JDK 1.4
 */
public class MdbConnectionFactoryDescriptor extends Descriptor {
    
    
    
    private String jndiName;
    private ResourcePrincipal defaultResourcePrincipal;
    
    public MdbConnectionFactoryDescriptor() {
        
    }
    
    /** Getter for property defaultResourcePrincipal.
     * @return Value of property defaultResourcePrincipal.
     */
    public ResourcePrincipal getDefaultResourcePrincipal() {
        return defaultResourcePrincipal;
    }
    
    /** Setter for property defaultResourcePrincipal.
     * @param defaultResourcePrincipal New value of property defaultResourcePrincipal.
     */
    public void setDefaultResourcePrincipal(ResourcePrincipal defaultResourcePrincipal) {
        this.defaultResourcePrincipal = defaultResourcePrincipal;
    }
    
    /** Getter for property jndiName.
     * @return Value of property jndiName.
     */
    public java.lang.String getJndiName() {
        return jndiName;
    }
    
    /** Setter for property jndiName.
     * @param jndiName New value of property jndiName.
     */
    public void setJndiName(java.lang.String jndiName) {
        this.jndiName = jndiName;
    }
    
}

