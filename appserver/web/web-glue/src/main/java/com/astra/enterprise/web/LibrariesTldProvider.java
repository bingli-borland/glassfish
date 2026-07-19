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


package com.astra.enterprise.web;

import com.sun.enterprise.util.net.JarURIPattern;
import com.astra.enterprise.api.admin.ServerEnvironment;
import com.astra.enterprise.api.web.TldProvider;
import javax.inject.Inject;

import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.PostConstruct;
import javax.inject.Singleton;

import java.io.File;
import java.io.FileFilter;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * Implementation of TldProvider for libraries in lib and DOMAIN_ROOT/lib/applibs.
 * @author Shing Wai Chan
 */

@Service(name="librariesTld")
@Singleton
public class LibrariesTldProvider implements TldProvider, PostConstruct {

    @Inject
    private ServerEnvironment serverEnvironment;

    private Map<URI, List<String>> tldMap = new HashMap<URI, List<String>>();

    /**
     * Gets the name of this TldProvider
     */
    public String getName() {
        return "librariesTld";
    }

    /**
     * Gets a mapping from JAR files to their TLD resources.
     */
    public Map<URI, List<String>> getTldMap() {
        return cloneTldMap();
    }

    /**
     * Gets a mapping from JAR files to their TLD resources
     * that are known to contain listener declarations.
     */
    public Map<URI, List<String>> getTldListenerMap() {
        // return the whole map as the content for tld files is not known
        return cloneTldMap();
    }

    @SuppressWarnings("unchecked")
    private Map<URI, List<String>> cloneTldMap() {
        return (Map<URI, List<String>>)((HashMap<URI, List<String>>)tldMap).clone();
    }
 
    public void postConstruct() {
        File[] domainLibJars = serverEnvironment.getLibPath().listFiles(
                new FileFilter() {
                    public boolean accept(File path) {
                        return (path.isFile() && path.getName().endsWith(".jar"));
                    }
                });

        if (domainLibJars != null && domainLibJars.length > 0) {
            List <URI> uris = new ArrayList<URI>();
            for (File f : domainLibJars) {
               uris.add(f.toURI());
            }

            Pattern pattern = Pattern.compile("META-INF/.*\\.tld");
            for (URI uri : uris) {
                List<String> entries =  JarURIPattern.getJarEntries(uri, pattern);
                if (entries != null && entries.size() > 0) {
                    tldMap.put(uri, entries);
                }
            }
        }
    }
}
