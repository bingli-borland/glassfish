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
 * ComponentInfo.java
 *
 * Created on November 1, 2005, 5:23 PM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package com.astra.enterprise.apf;

import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.lang.reflect.Constructor;

/**
 * This class encapsulates information about a component (usually a Java EE 
 * component). 
 * @author Jerome Dochez
 */
public interface ComponentInfo {
    
    /*
     * @return the list of constructors
     */
    public Constructor[] getConstructors();
    
    /*
     * @return the list of public methods
     */
    public Method[] getMethods();
    
    /*
     * @return the list of public fields
     */
    public Field[] getFields();
    
}
