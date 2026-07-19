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


/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.astra.enterprise.flashlight.xml;

public class XmlProbeParam {
    String name = null;
    String type = null;

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }
    public XmlProbeParam(String name, String type) {
        this.name = name;
        this.type = type;
    }

    @Override
    public String toString() {
        return " Name=" + name + " Type=" + type;
    }
}
