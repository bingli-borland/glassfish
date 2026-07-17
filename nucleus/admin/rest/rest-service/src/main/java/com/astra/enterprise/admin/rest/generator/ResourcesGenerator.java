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


package com.astra.enterprise.admin.rest.generator;

import org.jvnet.hk2.config.ConfigModel;
import org.jvnet.hk2.config.DomDocument;

/**
 * @author Mitesh Meswani
 */
public interface ResourcesGenerator {
    public static enum Strategy {TEXT, ASM}
    
    
    public ClassWriter getClassWriter(String className, String baseClassName, String resourcePath);

    void generateSingle(ConfigModel rootModel, DomDocument document);

    String endGeneration();
        
}
