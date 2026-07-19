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


package com.sun.enterprise.admin.servermgmt.domain;

import com.sun.enterprise.admin.servermgmt.stringsubs.StringSubstitutor;
import com.sun.enterprise.admin.servermgmt.template.TemplateInfoHolder;
import com.sun.enterprise.admin.servermgmt.xml.templateinfo.TemplateInfo;

public class DomainTemplate {

    private StringSubstitutor _stringSubstitutor;
    private String _location;
    private TemplateInfoHolder _templateInfoHolder;

    public DomainTemplate(TemplateInfoHolder tInfoHolder, StringSubstitutor substitutor, String location) {
        _templateInfoHolder = tInfoHolder;
        _stringSubstitutor = substitutor;
        _location = location;
    }

    /**
     * Checks if the template has string-subs.
     *
     * @return <code>true</code> If template has stringsubs.xml file.
     */
    public boolean hasStringsubs() {
        return _stringSubstitutor != null;
    }

    /**
     * Get's the information used to perform string subs on the template.
     *
     * @return The encapsulated string-subs
     */
    public StringSubstitutor getStringSubs() {
        return _stringSubstitutor;
    }

    /**
     * Get's the location of the actual template.
     *
     * @return Template location.
     */
    public String getLocation() {
        return _location;
    }

    public TemplateInfo getInfo() {
        return _templateInfoHolder.getTemplateInfo();
    }
}
