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


package com.sun.enterprise.universal.xml;

import java.io.*;
import javax.xml.stream.*;

/**
 * A place to put all the ugly boiler plate for parsing an XML file.
 * @author Byron Nevins
 */
public final class XmlParserHelper {

    public XmlParserHelper(final File f) throws FileNotFoundException, XMLStreamException {
        reader = new InputStreamReader(new FileInputStream(f));
        parser = XMLInputFactory.newInstance().createXMLStreamReader(
                f.toURI().toString(), reader);
    }

    public final XMLStreamReader get() {
        return parser;
    }

    /**
     * Don't forget to call this method when finished!
     * Closes the parser and the stream
     */
    public final void stop() {
        // yes -- you **do** need to close BOTH of them!
        try {
            if (parser != null) {
                parser.close();
            }
        }
        catch (Exception e) {
            // ignore
        }
        try {
            if (reader != null) {
                reader.close();
            }
        }
        catch (Exception e) {
            // ignore
        }
    }

    private final XMLStreamReader parser;
    private final InputStreamReader reader;
}
