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


package com.astra.enterprise.config.support;

import java.net.*;
import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamException;

/**
 * @author Byron Nevins
 */
class DasReaderFilter extends ServerReaderFilter {
    DasReaderFilter(URL theDomainXml,
            XMLInputFactory theXif) throws XMLStreamException {
        super(theDomainXml, theXif);
    }

    /**
     * DAS wants ALL elements so just return false!
     * @return
     * @throws XMLStreamException
     */
    @Override
    boolean filterOut() throws XMLStreamException {
        return false;
    }

    @Override
    String configWasFound() {
        return null;
    }
}
