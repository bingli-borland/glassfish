/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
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
