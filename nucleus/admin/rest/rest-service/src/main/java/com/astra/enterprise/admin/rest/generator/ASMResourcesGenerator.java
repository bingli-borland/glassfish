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


package com.astra.enterprise.admin.rest.generator;

import org.glassfish.hk2.api.ServiceLocator;

/**
 * @author Ludovic Champenois
 */
public class ASMResourcesGenerator extends ResourcesGeneratorBase {

    protected final static String GENERATED_PATH = "com/astra/enterprise/admin/rest/resources/generatedASM/";
    protected final static String GENERATED_PACKAGE = GENERATED_PATH.replace("/", ".");

    public ASMResourcesGenerator(ServiceLocator habitat) {
        super(habitat);
    }

    @Override
    public ClassWriter getClassWriter(String className, String baseClassName, String resourcePath) {
        try {
            Class.forName(GENERATED_PACKAGE + "." + className);
            return null;
        } catch (ClassNotFoundException ex) {
            ClassWriter writer = new ASMClassWriter(habitat, GENERATED_PATH, className, baseClassName, resourcePath);
            return writer;
        }
    }

    @Override
    public String endGeneration() {
        return "Code Generation done at  ";
    }
}
