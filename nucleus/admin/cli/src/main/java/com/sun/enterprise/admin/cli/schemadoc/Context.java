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


package com.sun.enterprise.admin.cli.schemadoc;

import java.util.Map;
import java.util.HashMap;
import java.io.File;

public class Context {
    private Boolean showSubclasses;
    private Boolean showDeprecated;
    private File docDir;
    private Map<String, ClassDef> classDefs = new HashMap<String, ClassDef>();
    private String rootClassName;

    public Context(Map<String, ClassDef> classDefs, File docDir, Boolean showDeprecated,
        Boolean showSubclasses, String className) {
        this.classDefs = classDefs;
        this.docDir = docDir;
        this.showDeprecated = showDeprecated;
        this.showSubclasses = showSubclasses;
        rootClassName = className;
    }

    public Map<String, ClassDef> getClassDefs() {
        return classDefs;
    }

    public File getDocDir() {
        return docDir;
    }

    public Boolean getShowDeprecated() {
        return showDeprecated;
    }

    public Boolean getShowSubclasses() {
        return showSubclasses;
    }

    public String getRootClassName() {
        return rootClassName;
    }
}
