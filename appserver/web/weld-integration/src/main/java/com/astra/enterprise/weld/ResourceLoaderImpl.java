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


package com.astra.enterprise.weld;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Enumeration;
import org.jboss.weld.resources.spi.ResourceLoader;
import org.jboss.weld.resources.spi.ResourceLoadingException;
import org.jvnet.hk2.annotations.Service;

/**
 * This is implementation of ResourceLoader interface. One instance of this class
 * is created for each bean deployment archive. This class ensures that resource
 * is loaded using class loader for that bean deployment archive.
 * 
 * This was needed to fix issue : http://java.net/jira/browse/GLASSFISH-17396
 *
 * @author kshitiz
 */
@Service
public class ResourceLoaderImpl implements ResourceLoader{

    private ClassLoader classLoader;

    public ResourceLoaderImpl(ClassLoader cl) {
        classLoader = cl;
    }

    @Override
    public Class<?> classForName(String name) {
        ClassLoader cl = getClassLoader();
        try {
            if (cl != null) {
                return cl.loadClass(name);
            } else {
                return Class.forName(name);
            }
        } catch (ClassNotFoundException e) {
            throw new ResourceLoadingException("Error loading class " + name, e);
        } catch (NoClassDefFoundError e) {
            throw new ResourceLoadingException("Error loading class " + name, e);
        } catch (TypeNotPresentException e) {
            throw new ResourceLoadingException("Error loading class " + name, e);
        }
    }

    @Override
    public URL getResource(String name) {
        ClassLoader cl = getClassLoader();
        if (cl != null) {
            return cl.getResource(name);
        } else {
            return ResourceLoaderImpl.class.getResource(name);
        }
    }

    @Override
    public Collection<URL> getResources(String name) {
        ClassLoader cl = getClassLoader();
        try {
            if (cl != null) {
                return getCollection(cl.getResources(name));
            } else {
                return getCollection((getClass().getClassLoader().getResources(name)));
            }
        } catch (IOException e) {
            throw new ResourceLoadingException("Error loading resource " + name, e);
        }
    }

    @Override
    public void cleanup() {
    }

    private ClassLoader getClassLoader(){
        if(classLoader != null){
            return classLoader;
        }
        return Thread.currentThread().getContextClassLoader();
    }

    private Collection<URL> getCollection(Enumeration<URL> resources) {
        ArrayList<URL> urls = new ArrayList<URL>();
        while(resources.hasMoreElements()){
            urls.add(resources.nextElement());
        }
        return urls;
    }

}
