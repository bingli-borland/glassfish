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


package org.jvnet.hk2.config.generator.maven;

import java.io.File;

/**
 * @goal generate-test-injectors
 * @phase generate-test-sources 
 * @requiresDependencyResolution test
 */
public class TestConfigGeneratorMojo extends AbstractConfigGeneratorMojo {
    
    /**
     * @parameter expression="${project.build.testOutputDirectory}"
     */
    private File outputDirectory;
    
    /**
     * @parameter expression="${project.build.testSourceDirectory}"
     */
    private File sourceDirectory;    

    private static String generatedDirectory;
    static {
        StringBuilder sb = new StringBuilder();
        sb.append(GENERATED_SOURCES).append(File.separatorChar).append(TEST_NAME).append(File.separatorChar).append(JAVA_NAME);
        generatedDirectory = sb.toString();
    }
    
    @Override
    protected File getSourceDirectory() {
        return sourceDirectory;
    }    

    @Override
        protected File getGeneratedDirectory() {
            return new File(project.getBuild().getDirectory(),generatedDirectory);
    }

    @Override
    protected File getOutputDirectory() {
        return outputDirectory;
    }

    @Override
    protected void addCompileSourceRoot(String path) {
        project.addTestCompileSourceRoot(path);
    }
}
