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

package com.astra.enterprise.flashlight.datatree.factory;
import java.lang.reflect.Method;
import com.astra.enterprise.flashlight.datatree.TreeNode;
import com.astra.enterprise.flashlight.datatree.MethodInvoker;
import com.astra.enterprise.flashlight.datatree.impl.MethodInvokerImpl;
import com.astra.enterprise.flashlight.datatree.impl.TreeNodeImpl;

/**
 *
 * @author Harpreet Singh
 */
public class TreeNodeFactory {
    
    public static TreeNode createTreeNode (String name, Object instance, 
            String category){
        TreeNode tn = new TreeNodeImpl (name, category);
        tn.setEnabled (true);
        return tn;
    }
    
    public static TreeNode createMethodInvoker (String name, Object instance, 
            String category, Method m){
           
        TreeNode tn = new MethodInvokerImpl();
        tn.setName(name);
        ((MethodInvoker)tn).setInstance (instance);
        ((MethodInvoker)tn).setMethod (m);
        tn.setCategory(category);
        tn.setEnabled(true);
        return tn;
    } 
    
}
