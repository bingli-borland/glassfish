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
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.astra.enterprise.flashlight;

import com.astra.enterprise.flashlight.datatree.TreeNode;
import org.jvnet.hk2.annotations.Contract;

/**
 * @author Harpreet Singh
 */
@Contract
public interface MonitoringRuntimeDataRegistry {
    
    public void add (String name, TreeNode node);
    /*
    public void remove (String name);
    */
    
    /**
     * @param name of the top node in the registry
     * @return TreeNode
     */
    public TreeNode get (String name);

}
