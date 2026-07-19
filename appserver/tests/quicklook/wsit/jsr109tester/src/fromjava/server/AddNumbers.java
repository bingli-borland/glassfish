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


package fromjava.server;

import javax.xml.stream.XMLInputFactory;

/**
 * Simple Webservice to be deployed using jsr109
 */
@javax.jws.WebService
public class AddNumbers {
    
    public int addNumbers (int number1, int number2) {
        
        // verify the stax tck property is set on woodstox by default
        if (!(Boolean)XMLInputFactory.newFactory().getProperty("com.ctc.wstx.returnNullForDefaultNamespace")) {
            throw new IllegalStateException("Woodstox does not have required stax tck com.ctc.wstx.returnNullForDefaultNamespace property set.");
        }
        
        return number1 + number2;
    }    

}
