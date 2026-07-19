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
 * MethodPermissionDescriptor.java
 *
 * Created on December 6, 2001, 2:32 PM
 */

package com.sun.enterprise.deployment;

import java.util.Collection;
import java.util.Iterator;
import java.util.Vector;

/**
 * This class defines a method permission information in the assembly 
 * descriptor
 *
 * @author  Jerome Dochez
 * @version 
 */
public class MethodPermissionDescriptor extends DescribableDescriptor {
         
    Vector methods = new Vector();
    Vector mps = new Vector() ;
    
    /** Creates new MethodPermissionDescriptor */
    public MethodPermissionDescriptor() {        
    }
    
    public void addMethod(MethodDescriptor aMethod) {
        methods.add(aMethod);
    }
    
    public void addMethods(Collection methods) {
        this.methods.addAll(methods);
    }
    
    public void addMethodPermission(MethodPermission mp) {
        mps.add(mp);
    }
    
    public MethodDescriptor[] getMethods() {
        MethodDescriptor[] array = new MethodDescriptor[methods.size()];
        methods.copyInto(array);
        return array;        
    }
    
    public MethodPermission[] getMethodPermissions() {
        MethodPermission[] array = new MethodPermission[mps.size()];
        mps.copyInto(array);
        return array;        
    }
        
    public void print(StringBuffer toStringBuffer) {
        StringBuffer buffer = toStringBuffer;
        buffer.append("Method Permission " + (getDescription()==null?"":getDescription()) );
        buffer.append("\nFor the following Permissions ");
        for (Iterator mpsIterator = mps.iterator();mpsIterator.hasNext();) {
            MethodPermission mp = (MethodPermission) mpsIterator.next();
            mp.print(buffer);
            buffer.append("\n");
        }
        buffer.append("\nFor the following ").append(methods.size()).append(" methods\n");
        for (Iterator methodsIterator = methods.iterator();methodsIterator.hasNext();) {
            MethodDescriptor md = (MethodDescriptor) methodsIterator.next();
            md.print(buffer);
            buffer.append("\n");
        }
    }
}
