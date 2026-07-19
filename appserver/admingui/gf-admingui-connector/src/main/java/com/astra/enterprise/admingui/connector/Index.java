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


package com.astra.enterprise.admingui.connector;

import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.Configured;
import org.jvnet.hk2.config.Element;

import java.util.List;


/**
 *  <p>	This class is configured via XML (i.e. a console-config.xml file).
 *  	This is done via the HK2 <code>ConfigParser</code>.</p>
 *
 *  @author Ken Paulsen	(ken.paulsen@sun.com)
 */
@Configured(name="index")
public class Index {
    /**
     *	<p> Accessor for child {@link TOCItem}s.</p>
     */
    public List<IndexItem> getIndexItems() {
	return this.indexItems;
    }

    /**
     *	<p> {@link IntegrationPoint}s setter.</p>
     */
    @Element("indexitem")
    public void setIndexItems(List<IndexItem> indexItems) {
	this.indexItems = indexItems;
    }

    /**
     *
     */
    public String getVersion() {
	return this.version;
    }

    /**
     *
     */
    @Attribute(required=true)
    public void setVersion(String version) {
	this.version = version;
    }


    private String version;
    private List<IndexItem> indexItems;
}
