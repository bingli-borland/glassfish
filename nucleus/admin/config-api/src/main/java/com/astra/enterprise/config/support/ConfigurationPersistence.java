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

import org.jvnet.hk2.annotations.Contract;
import org.jvnet.hk2.config.DomDocument;

import javax.xml.stream.XMLStreamException;
import java.io.IOException;

/**
 * Contract defining services capable of persisting the configuration.
 *
 * @author Jerome Dochez
 */
@Contract
public interface ConfigurationPersistence {

    /**
     * callback when the new {@link DomDocument} instance should be saved to an
     * external media like a file
     * @param doc the new document instance
     * @throws IOException if the file cannot be opened/written/closed
     * @throws XMLStreamException if the xml cannot be written out successfully
     */
    public void save(DomDocument doc) throws IOException, XMLStreamException;
}
