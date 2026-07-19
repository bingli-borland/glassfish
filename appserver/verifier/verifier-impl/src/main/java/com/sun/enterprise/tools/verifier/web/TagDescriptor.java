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


package com.sun.enterprise.tools.verifier.web;

import org.w3c.dom.NodeList;
import org.w3c.dom.Node;

/**
 * This is the descriptor class for the tag element of the taglib root element
 * for a .tld file used in a jsp.
 */
public class TagDescriptor {
    Node node;
    public static final String TAG_CLASS_NAME = "tag-class"; // NOI18N
    public static final String TAG_CLASS_1_1_NAME = "tagclass"; // NOI18N
    public static final String DYNAMIC_ATTRIB = "dynamic-attributes"; // NOI18N
    public static final String _FALSE = "false"; // NOI18N
    public static final String TAG_NAME = "name"; // NOI18N

    public TagDescriptor (Node n) {
        this.node=n;
    }

    /**
     * <tag-class>className<tag-class>
     * @return class name as String
     */
    public String getTagClass() {
        NodeList n1 = node.getChildNodes();
        String className = null;
        for (int k = 0; k < n1.getLength(); k++) {
            String name = n1.item(k).getNodeName();
            if (name == TAG_CLASS_NAME || name == TAG_CLASS_1_1_NAME) {
                className = n1.item(k).getFirstChild().getNodeValue();
            }
        }
        return className;
    }

    /**
     *
     * @return dynamic-attributes value defined for a tag
     */
    public String getDynamicAttributes() {
        NodeList n1 = node.getChildNodes();
        String dynAttr = _FALSE;
        for (int k = 0; k < n1.getLength(); k++) {
            String name = n1.item(k).getNodeName();
            if (name == DYNAMIC_ATTRIB) {
                dynAttr = n1.item(k).getFirstChild().getNodeValue();
            }
        }
        return dynAttr;
    }

    /**
     *
     * @return name of the tag
     */
    public String getTagName() {
        NodeList n1 = node.getChildNodes();
        String tagName = null;
        for (int k = 0; k < n1.getLength(); k++) {
            String name = n1.item(k).getNodeName();
            if (name == TAG_NAME) {
                 tagName = n1.item(k).getFirstChild().getNodeValue();
            }
        }
        return tagName;
    }
}
