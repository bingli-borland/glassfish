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


package com.astra.enterprise.grizzly.config;

import java.io.IOException;
import java.nio.charset.Charset;
import org.glassfish.grizzly.Connection;
import org.glassfish.grizzly.EmptyCompletionHandler;
import org.glassfish.grizzly.filterchain.BaseFilter;
import org.glassfish.grizzly.filterchain.FilterChainContext;
import org.glassfish.grizzly.filterchain.NextAction;
import org.glassfish.grizzly.memory.Buffers;
import org.glassfish.grizzly.memory.MemoryManager;

/**
 *
 * @author oleksiys
 */
public class XProtocolFilter extends BaseFilter {
    public static final Charset CHARSET = Charset.forName("ISO-8859-1");

    @Override
    public NextAction handleRead(final FilterChainContext ctx) throws IOException {
        final Connection connection = ctx.getConnection();
        final MemoryManager memoryManager = connection.getTransport().getMemoryManager();
        ctx.write(Buffers.wrap(memoryManager, "X-Protocol-Response", CHARSET));

        ctx.flush(new EmptyCompletionHandler() {

            @Override
            public void completed(Object result) {
                connection.closeSilently();
            }

        });
        return ctx.getStopAction();
    }
}
