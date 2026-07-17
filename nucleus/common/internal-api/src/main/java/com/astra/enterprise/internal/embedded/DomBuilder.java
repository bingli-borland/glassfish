/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.internal.embedded;

import org.w3c.dom.Element;

final class DomBuilder {
    private Element current;

    DomBuilder(Element current) {
        this.current = current;
    }

    DomBuilder addElement(String name) {
        Element e = current.getOwnerDocument().createElement(name);
        current.appendChild(e);
        current = e;
        return this;
    }

    DomBuilder attribute(String name, Object value) {
        current.setAttribute(name,value.toString());
        return this;
    }
}
