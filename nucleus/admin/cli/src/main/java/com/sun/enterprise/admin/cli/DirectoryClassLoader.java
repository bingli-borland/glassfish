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


package com.sun.enterprise.admin.cli;

import java.io.*;
import java.net.*;
import java.util.*;

import com.sun.enterprise.universal.i18n.LocalStringsImpl;

/**
 * A class loader that loads classes from all jar files
 * in a specified directory.
 */
public class DirectoryClassLoader extends URLClassLoader {
    private static final LocalStringsImpl strings =
            new LocalStringsImpl(DirectoryClassLoader.class);

    /**
     * Create a DirectoryClassLoader to load from jar files in
     * the specified directory, with the specified parent class loader.
     *
     * @param dir the directory of jar files to load from
     * @param parent the parent class loader
     * @throws IOException if the directory can't be accessed
     */
    public DirectoryClassLoader(String dir, ClassLoader parent) throws IOException {
        super(getJars(new File(dir)), parent);
    }
    
    public DirectoryClassLoader(Set<File> jarsAndDirs, ClassLoader parent) throws IOException {
        super(getJars(jarsAndDirs), parent);
    }

    /**
     * Create a DirectoryClassLoader to load from jar files in
     * the specified directory, with the specified parent class loader.
     *
     * @param dir the directory of jar files to load from
     * @param parent the parent class loader
     * @throws IOException if the directory can't be accessed
     */
    public DirectoryClassLoader(File dir, ClassLoader parent)
                        throws IOException {
        super(getJars(dir), parent);
    }
    
    private static URL[] getJars(Set<File> jarsAndDirs) throws IOException {
        if (jarsAndDirs == null) {
            throw new IOException(strings.get("DirError", ""));
        }
        Collection<URL> result = new ArrayList<URL>();
        for (File jd : jarsAndDirs) {
            if (jd.isDirectory()) {
                result.addAll(Arrays.asList(getJars(jd)));
            } else {
                result.add(jd.toURI().toURL());
            }
        }
        return result.toArray(new URL[result.size()]);
    }

    private static URL[] getJars(File dir) throws IOException {
        File[] fjars = dir.listFiles(new FilenameFilter() {
            public boolean accept(File dir, String name) {
                return name.endsWith(".jar");
            }
        });
        if (fjars == null)
            throw new IOException(strings.get("DirError", dir));
        URL[] jars = new URL[fjars.length];
        for (int i = 0; i < fjars.length; i++)
            jars[i] = fjars[i].toURI().toURL();
        return jars;
    }
}
