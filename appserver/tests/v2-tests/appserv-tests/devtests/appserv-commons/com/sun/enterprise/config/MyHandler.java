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


package com.sun.enterprise.config;

import org.xml.sax.helpers.DefaultHandler;
import org.xml.sax.InputSource;
import java.io.FileReader;
import java.io.File;

public class MyHandler extends DefaultHandler
{
    public InputSource resolveEntity (String publicId, String systemId) {
        try {
            return new InputSource(new FileReader (new File("domain.dtd")));
        }
        catch (Exception e){
            return null;
        }
            
    }
}
