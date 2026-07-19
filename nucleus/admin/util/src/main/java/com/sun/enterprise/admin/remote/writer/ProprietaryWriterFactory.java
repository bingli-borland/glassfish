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


package com.sun.enterprise.admin.remote.writer;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author martinmares
 */
public class ProprietaryWriterFactory {
    
    private static final List<ProprietaryWriter> proprietaryWriters;
    static {
        proprietaryWriters = new ArrayList<ProprietaryWriter>(2);
        proprietaryWriters.add(new ParameterMapFormProprietaryWriter());
        proprietaryWriters.add(new MultipartProprietaryWriter());
    }
    
    public static ProprietaryWriter getWriter(final Object entity) {
        for (ProprietaryWriter pw : proprietaryWriters) {
            if (pw.isWriteable(entity)) {
                return pw;
            }
        }
        return null;
    }
    
}
