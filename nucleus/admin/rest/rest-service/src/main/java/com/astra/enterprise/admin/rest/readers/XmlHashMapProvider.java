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


package com.astra.enterprise.admin.rest.readers;

import java.io.InputStream;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.HashMap;

import javax.ws.rs.Consumes;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.ext.MessageBodyReader;
import javax.ws.rs.ext.Provider;
import com.astra.enterprise.admin.rest.provider.ProviderUtil;

/**
  * @author Rajeshwar Patil
 */
@Consumes(MediaType.APPLICATION_XML)
@Provider
public class XmlHashMapProvider extends ProviderUtil implements MessageBodyReader<HashMap<String, String>> {

    @Override
    public boolean isReadable(Class<?> type, Type genericType, Annotation[] annotations, MediaType mediaType) {
        return type.equals(HashMap.class);
    }

    @Override
    public HashMap<String, String> readFrom(Class<HashMap<String, String>> type, Type genericType,
        Annotation[] annotations, MediaType mediaType, MultivaluedMap<String, String> headers, 
        InputStream in) throws IOException {
        try {
            XmlInputObject xmlObject = new XmlInputObject(in);
            return getStringMap((HashMap)xmlObject.initializeMap());
        } catch (InputException exception) {
            HashMap map = new HashMap();
            map.put("error", "Entity Parsing Error: " + exception.getMessage());
              
            return map;
            ///throw new RuntimeException(exception); 
        }
    }
}
