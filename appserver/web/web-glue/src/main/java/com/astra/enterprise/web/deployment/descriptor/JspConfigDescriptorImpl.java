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


package com.astra.enterprise.web.deployment.descriptor;

import com.astra.enterprise.deployment.common.Descriptor;

import java.util.*;
import javax.servlet.descriptor.JspConfigDescriptor;
import javax.servlet.descriptor.JspPropertyGroupDescriptor;
import javax.servlet.descriptor.TaglibDescriptor;

/**
 * This is a descriptor for the taglib config used in a web application.
 */
public class JspConfigDescriptorImpl extends Descriptor
        implements JspConfigDescriptor {

    private Set<TaglibDescriptor> taglibs = null;
    private Vector<JspPropertyGroupDescriptor> jspGroups = null;

    public void add(JspConfigDescriptorImpl jspConfigDesc) {
        if (jspConfigDesc.taglibs != null) {
            getTaglibs().addAll(jspConfigDesc.taglibs);
        }

        if (jspConfigDesc.jspGroups != null) {
            getJspPropertyGroups().addAll(jspConfigDesc.jspGroups);
        }
    }

    /**
     * return the set of tag lib elements
     */
    public Set<TaglibDescriptor> getTaglibs() {
        if (taglibs == null) {
            taglibs = new HashSet<TaglibDescriptor>();
        }
        return taglibs;
    }

    /**
     * add a tag lib element to the set.
     */
    public void addTagLib(TagLibConfigurationDescriptor desc) {
        getTaglibs().add(desc);
    }

    /**
     * remove a tag lib element from the set.
     */
    public void removeTagLib(TagLibConfigurationDescriptor desc) {
        getTaglibs().remove(desc);
    }

    /**
     * return Collection of jsp-group elements
     */
    public Collection<JspPropertyGroupDescriptor> getJspPropertyGroups() {
        if (jspGroups == null) {
            jspGroups = new Vector<JspPropertyGroupDescriptor>();
        }
        return jspGroups;
    }

    /**
     * add a jsp group element to the set.
     */
    public void addJspGroup(JspGroupDescriptor desc) {
        getJspPropertyGroups().add(desc);
    }

    /**
     * remove a jsp group element from the set.
     */
    public void removeJspGroup(JspGroupDescriptor desc) {
        getJspPropertyGroups().remove(desc);
    }

    /**
     * @return a string describing the values I hold
     */
    public void print(StringBuffer toStringBuffer) {
        toStringBuffer.append("\nTagLibs : ").append(taglibs).append(
            " jsp groups:").append(jspGroups);
    }
}
