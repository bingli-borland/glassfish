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


package com.sun.enterprise.admin.remote.reader;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author martinmares
 */
public class ProprietaryReaderFactory {
    
    private static final List<ProprietaryReader> proprietaryReaders;
    static {
        proprietaryReaders = new ArrayList<ProprietaryReader>(7);
        proprietaryReaders.add(new StringProprietaryReader());
        ActionReportJsonProprietaryReader rdr = new ActionReportJsonProprietaryReader();
        proprietaryReaders.add(rdr);
        proprietaryReaders.add(new ParamsWithPayloadJsonProprietaryReader(rdr));
        proprietaryReaders.add(new AdminCommandStateJsonProprietaryReader());
        proprietaryReaders.add(new MultipartProprietaryReader(rdr));
        proprietaryReaders.add(new ProgressStatusDTOJsonProprietaryReader());
        proprietaryReaders.add(new ProgressStatusEventJsonProprietaryReader());
    }
    
    public static <T> ProprietaryReader<T> getReader(final Class<T> type, final String mediaType) {
        for (ProprietaryReader pr : proprietaryReaders) {
            if (pr.isReadable(type, mediaType)) {
                return pr;
            }
        }
        return null;
    }
    
}
