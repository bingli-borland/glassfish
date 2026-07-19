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


package com.astra.enterprise.internal.data;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Enumeration;
import java.util.LinkedList;
import java.util.List;

import org.glassfish.hk2.bootstrap.DescriptorFileFinder;

/**
 * This DescriptorFileFinder is used to find all of the META-INF/hk2-locator/application files
 * in the application
 * 
 * @author jwells
 *
 */
public class ApplicationDescriptorFileFinder implements DescriptorFileFinder {
    
    private final String resourceName;
    private final ClassLoader loaderToUse;
    
    /* package */
    ApplicationDescriptorFileFinder(ClassLoader loaderToUse, String resourceName) {
        this.resourceName = resourceName;
        this.loaderToUse = loaderToUse;
    }

    @Override
    public List<InputStream> findDescriptorFiles() throws IOException {
        Enumeration<URL> urls = loaderToUse.getResources(resourceName);

        LinkedList<InputStream> retVal = new LinkedList<InputStream>();
        
        while (urls.hasMoreElements()) {
            URL url = urls.nextElement();
            
            retVal.add(url.openStream());
        }
                
        return retVal;
    }

}
