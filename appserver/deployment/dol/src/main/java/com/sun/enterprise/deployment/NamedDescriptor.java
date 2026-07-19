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

    /**
    * Objects implementing this interface have a JNDI
    ** name property.
    * 
    *@author Danny Coward
    */

public interface NamedDescriptor {

    /**
    * The name of this descriptor.
    *
     * @return java.lang.String name
     */
    public String getName();

     /** 
     * Returns the JNDI name property of the receiver.
     *
     * @return java.lang.String JNDI name
     */

    public String getJndiName();
    
    /**  
     * Sets the JNDI name property of the reciever as a String.
     *   
     * @param jndiName the new JNDI name of the receiver.  
     *
     */
    public void setJndiName(String jndiName);
    
}
