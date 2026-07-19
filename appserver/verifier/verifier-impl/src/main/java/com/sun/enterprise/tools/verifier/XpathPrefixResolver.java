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


package com.sun.enterprise.tools.verifier;

import org.w3c.dom.Node;

import com.sun.org.apache.xml.internal.utils.PrefixResolverDefault;

public class XpathPrefixResolver extends PrefixResolverDefault {

    public static final String fakeXPrefix = "xpathfake"; // NOI18N

    public XpathPrefixResolver(Node node) {
        super(node);
    }

    public String getNamespaceForPrefix(String prefix, Node nc) {
        if (prefix.equals(fakeXPrefix)) {
            return "http://java.sun.com/xml/ns/j2ee"; // NOI18N
        }
        return super.getNamespaceForPrefix(prefix, nc);
    }

} 
