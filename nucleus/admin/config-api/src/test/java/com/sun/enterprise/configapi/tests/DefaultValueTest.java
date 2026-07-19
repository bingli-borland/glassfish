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


package com.sun.enterprise.configapi.tests;

import com.astra.enterprise.grizzly.config.dom.*;
import static org.junit.Assert.assertEquals;
import org.junit.Before;
import org.junit.Test;
import org.jvnet.hk2.config.Attribute;
import org.jvnet.hk2.config.Dom;

/**
 * Test attribute and raw attribute access *
 */
public class DefaultValueTest extends ConfigApiTest {

    NetworkListener listener;

    public String getFileName() {
        return "DomainTest";
    }

    @Before
    public void setup() {
        NetworkListeners httpService = getHabitat().getService(NetworkListeners.class);
        listener = httpService.getNetworkListener().get(0);

    }

    @Test
    public void rawAttributeTest() throws NoSuchMethodException {

        String address = listener.getAddress();

        Dom raw = Dom.unwrap(listener);
        Attribute attr = raw.getProxyType().getMethod("getAddress").getAnnotation(Attribute.class);
        assertEquals(attr.defaultValue(), address);
        
        assertEquals(raw.attribute("address"), address);
        assertEquals(raw.rawAttribute("address"), address);

    }

    @Test
    public void defaultValueTest() {
        Protocols protocols = getHabitat().getService(Protocols.class);
        for (Protocol protocol : protocols.getProtocol()) {
            Http http = protocol.getHttp();
            System.out.println(http.getCompressableMimeType());
        }
        
    }

}
