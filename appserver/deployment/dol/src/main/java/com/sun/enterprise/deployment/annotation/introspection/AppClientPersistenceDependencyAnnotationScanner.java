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


package com.sun.enterprise.deployment.annotation.introspection;


import org.jvnet.hk2.annotations.Service;
import javax.inject.Singleton;

/**
 * Scans for annotations relevant to persistence units that indicate an app
 * client depends on at least one persistence unit.
 *
 * @author tjquinn
 */
@Service(name="car")
@Singleton
public class AppClientPersistenceDependencyAnnotationScanner extends AbstractAnnotationScanner {

    protected void init(java.util.Set<String> annotationsSet) {
        annotationsSet.add("Ljavax/persistence/PersistenceUnit");
        annotationsSet.add("Ljavax/persistence/PersistenceUnits");
    }
    
}
