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


package com.astra.enterprise.deployment.common;


/**
 * This class defines the minimum visitor API each descriptor 
 * is required to implement. 
 *
 * @author  Jerome Dochez
 */
public interface DescriptorVisitor {

    /**
     * visits a J2EE descriptor
     * @param descriptor descriptor to visit
     */
    public void accept(Descriptor descriptor);

    /**
     * get the visitor for its sub descriptor
     * @param sub descriptor to return visitor for 
     */
    public DescriptorVisitor getSubDescriptorVisitor(Descriptor subDescriptor);
}
