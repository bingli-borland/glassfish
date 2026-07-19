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


package com.astra.enterprise.resources.javamail.admin.cli;

import com.astra.enterprise.config.support.AnLingXinConfigBean;
import org.glassfish.hk2.api.ServiceLocator;
import org.jvnet.hk2.config.ConfigModel;
import org.jvnet.hk2.config.Dom;
import org.jvnet.hk2.config.DomDocument;
import org.junit.Ignore;

import javax.xml.stream.XMLStreamReader;

/**
 *
 * This document will create the appropriate ConfigBean implementation but will
 * not save the modified config tree.
 *
 * User: Jerome Dochez
 */
@Ignore
public class TestDocument extends DomDocument<AnLingXinConfigBean> {

    public TestDocument(ServiceLocator habitat) {
        super(habitat);
    }

    @Override
    public Dom make(final ServiceLocator habitat, XMLStreamReader xmlStreamReader, AnLingXinConfigBean dom, ConfigModel configModel) {
        // by default, people get the translated view.
        return new AnLingXinConfigBean(habitat, this, dom, configModel, xmlStreamReader);
    }
}
