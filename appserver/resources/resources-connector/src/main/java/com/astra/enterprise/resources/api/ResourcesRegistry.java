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


package com.astra.enterprise.resources.api;

import com.sun.enterprise.config.serverbeans.Resources;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ResourcesRegistry {

    private static Map<String, Map<String, Resources>> resourceConfigurations =
            new ConcurrentHashMap<String, Map<String, Resources>>();


    public static Resources getResources(String appName, String moduleName){
        Map<String, Resources> allResources = resourceConfigurations.get(appName);
        if(allResources != null){
            return allResources.get(moduleName);
        }
        return null;
    }

    public static Map<String, Resources> getResources(String appName){
        return resourceConfigurations.get(appName);
    }

    public static void putResources(String appName, Map<String, Resources> allResources){
        resourceConfigurations.put(appName, allResources);
    }

    public static Map<String, Resources> remove(String appName){
        return resourceConfigurations.remove(appName);
    }

}
