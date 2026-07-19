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


package com.astra.enterprise.devtests.web.portunif;

import org.glassfish.grizzly.Buffer;
import org.glassfish.grizzly.filterchain.FilterChainContext;
import org.glassfish.grizzly.portunif.PUContext;
import org.glassfish.grizzly.portunif.ProtocolFinder;


public class DummyProtocolFinder implements ProtocolFinder {
    private final static String name = "dummy-protocol";
    private byte[] signature = name.getBytes();

    public Result find(PUContext puc, FilterChainContext fcc) {
        final Buffer buffer = fcc.getMessage();
        if (buffer.remaining() >= signature.length) {
            final int start = buffer.position();

            for (int i = 0; i < signature.length; i++) {
                if (buffer.get(start + i) != signature[i]) {
                    return Result.NOT_FOUND;
                }
            }

            return Result.FOUND;
        }

        return Result.NEED_MORE_DATA;
    }
}
