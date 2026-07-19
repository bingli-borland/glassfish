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


package com.astra.enterprise.resources.admin.cli;

import com.astra.enterprise.resources.api.Resource;

import java.util.List;

/**
 * This class encapsulates the information of a sun-resources.xml
 * packaged inside an application.
 */

public class SunResourcesXML {
    /** the relative path of this sun-resources.xml to the application root */
    private String xmlPath;

    /** the parsed resources list from this sun-resources.xml  */
    private List<com.astra.enterprise.resources.api.Resource> resourcesList;

    public SunResourcesXML(String xPath, List<Resource> rList) {
        xmlPath = xPath;
        resourcesList = rList;
    }

    public String getXMLPath() {
        return xmlPath;
    }

    public void setXMLPath(String xPath) {
        xmlPath = xPath;
    }

    public List<com.astra.enterprise.resources.api.Resource> getResourcesList() {
        return resourcesList;
    }

    public void setResourcesList(List<com.astra.enterprise.resources.api.Resource> rList) {
        resourcesList = rList;
    }

}
