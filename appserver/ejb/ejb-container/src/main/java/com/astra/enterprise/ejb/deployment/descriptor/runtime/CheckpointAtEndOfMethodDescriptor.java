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

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.Vector;

import com.sun.enterprise.deployment.EjbDescriptor;
import com.sun.enterprise.deployment.MethodDescriptor;
import com.astra.enterprise.deployment.common.Descriptor;

public class CheckpointAtEndOfMethodDescriptor extends Descriptor {

    private ArrayList methodDescs = new ArrayList();
    private ArrayList convertedMethodDescs = new ArrayList();
    private EjbDescriptor ejbDescriptor = null;

    /** Default constructor. */
    public CheckpointAtEndOfMethodDescriptor() {
    }

     /**
      * Getter for method
      * @return Value of MethodDescriptor list
      */
    public ArrayList getMethodDescriptors() {
        return methodDescs;
    }

     /**
      * Getter for converted method
      * @return Value of style converted MethodDescriptor list
      */
    public ArrayList getConvertedMethodDescs() {
       if (convertedMethodDescs.isEmpty()) {
           convertStyleCheckpointedMethods();
       } 
       return convertedMethodDescs;
    }


    /**
      * Getter for ejbDescriptor
      * @return Value of ejbDescriptor
      */
    public EjbDescriptor getEjbDescriptor() {
        return ejbDescriptor;
    }

    /**
     * Setter for ejbDescriptors
     * @param ejbDescriptors New value of ejbDescriptor.
     */
    public void setEjbDescriptor(
        EjbDescriptor ejbDescriptor) {
        this.ejbDescriptor = ejbDescriptor;
    }


    /**
     * Setter for method
     * @param MethodDescriptor New value of MethodDescriptor to add.
     */
    public void addMethodDescriptor(MethodDescriptor methodDesc) {
        methodDescs.add(methodDesc);
    }

    private void convertStyleCheckpointedMethods() {
        Set allMethods = ejbDescriptor.getMethodDescriptors();
        for (Iterator mdItr = methodDescs.iterator(); mdItr.hasNext();) {
            MethodDescriptor methodDesc = (MethodDescriptor) mdItr.next();

            // the ejb-name element defined in the method element will
            // be always ignored and overriden by the one defined in 
            // ejb element
            methodDesc.setEjbName(ejbDescriptor.getName());

            // Convert to style 3 method descriptors
            Vector mds = 
                methodDesc.doStyleConversion(ejbDescriptor, allMethods);
            convertedMethodDescs.addAll(mds); 
        }
    }

    public boolean isCheckpointEnabledFor(MethodDescriptor methodDesc) {
        return getConvertedMethodDescs().contains(methodDesc);
    }
}
