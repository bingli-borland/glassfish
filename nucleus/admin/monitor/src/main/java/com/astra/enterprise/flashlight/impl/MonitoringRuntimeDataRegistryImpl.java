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

package com.astra.enterprise.flashlight.impl;

import com.astra.enterprise.flashlight.*;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import com.astra.enterprise.flashlight.datatree.TreeNode;

import org.jvnet.hk2.annotations.Service;
import javax.inject.Singleton;

/**
 * @author Harpreet Singh
 */

@Service
@Singleton
public class MonitoringRuntimeDataRegistryImpl 
        implements MonitoringRuntimeDataRegistry {
    
    
    protected Map<String, TreeNode> children =
            new ConcurrentHashMap<String, TreeNode>();


    public MonitoringRuntimeDataRegistryImpl (){      
    }
    
    public void add(String name, TreeNode node) {
        if (name != null )
             children.put(name, node);
        else {
            throw new RuntimeException ("MonitoringRuntimeDataRegistry does not take null keys");
        }
    }

    public void remove(String name) {
        if (name != null)
            children.remove(name);
    }

    public TreeNode get (String name) {
        TreeNode node = (name != null)? children.get(name): null;
        return node;
    }
}
