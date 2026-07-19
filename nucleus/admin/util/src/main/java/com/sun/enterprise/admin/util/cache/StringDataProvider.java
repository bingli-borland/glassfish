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


package com.sun.enterprise.admin.util.cache;

import com.sun.enterprise.util.io.FileUtils;
import java.io.*;
import java.nio.charset.Charset;
import org.jvnet.hk2.annotations.Service;

/** DataProvider for String
 *
 * @author mmares
 */
@Service
public class StringDataProvider implements DataProvider {
    
    private Charset charset;
    
    public StringDataProvider() {
        try {
            charset = Charset.forName("UTF-8");
        } catch (Exception ex) {
            charset = Charset.defaultCharset();
        }
    }

    @Override
    public boolean accept(Class clazz) {
        return String.class.isAssignableFrom(clazz);
    }

    @Override
    public void writeToStream(Object o, OutputStream stream) throws IOException {
        String str = (String) o;
        stream.write(str.getBytes(charset));
    }

    @Override
    public Object toInstance(InputStream stream, Class clazz) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        FileUtils.copy(stream, baos, 0);
        return new String(baos.toByteArray(), charset);
    }
    
}
