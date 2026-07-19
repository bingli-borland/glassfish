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

package com.astra.enterprise.flashlight.datatree.impl;

/**
 *
 * @author Harpreet Singh
 */
public class TreeNodeImpl extends AbstractTreeNode {
    
    public TreeNodeImpl(String name, String category){
        setName (name);
        setCategory (category);
        setEnabled (true);
    }

}
