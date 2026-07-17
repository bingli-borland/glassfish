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


package com.astra.enterprise.grizzly.extras.addons;

import java.io.IOException;
import com.astra.enterprise.grizzly.config.ConfigAwareElement;
import com.astra.enterprise.grizzly.config.dom.Http;
import com.astra.enterprise.grizzly.config.dom.NetworkListener;
import org.glassfish.grizzly.filterchain.FilterChainContext;
import org.glassfish.grizzly.http.HttpContent;
import org.glassfish.grizzly.http.server.AddOn;
import org.glassfish.grizzly.http.server.util.Mapper;
import org.glassfish.grizzly.websockets.WebSocketAddOn;
import org.glassfish.grizzly.websockets.WebSocketEngine;
import org.glassfish.grizzly.websockets.WebSocketFilter;
import org.glassfish.hk2.api.ServiceLocator;
import com.astra.enterprise.internal.grizzly.ContextMapper;
import org.jvnet.hk2.annotations.ContractsProvided;
import org.jvnet.hk2.annotations.Service;

/**
 * Websocket service.
 *
 * @author Alexey Stashok
 */
@Service(name="websocket")
@ContractsProvided({WebSocketAddOnProvider.class, AddOn.class})
public class WebSocketAddOnProvider extends WebSocketAddOn implements ConfigAwareElement<Http> {

    private Mapper mapper;
    
    @Override
    public void configure(ServiceLocator habitat,
            NetworkListener networkListener, Http configuration) {
        mapper = getMapper(habitat, networkListener);
        
        setTimeoutInSeconds(Long.parseLong(configuration.getWebsocketsTimeoutSeconds()));
    }

    @Override
    protected WebSocketFilter createWebSocketFilter() {
        return new GlassfishWebSocketFilter(mapper, getTimeoutInSeconds());
    }

    private static Mapper getMapper(final ServiceLocator habitat,
            final NetworkListener listener) {
        
        final int port;
        try {
            port = Integer.parseInt(listener.getPort());
        } catch (NumberFormatException e) {
            throw new IllegalStateException("Port number is not integer");
        }
        
        for (Mapper m : habitat.<Mapper>getAllServices(Mapper.class)) {
            if (m.getPort() == port &&
                    m instanceof ContextMapper) {
                ContextMapper cm = (ContextMapper) m;
                if (listener.getName().equals(cm.getId())) {
                    return m;
                }
            }
        }
        
        return null;
    }
    
    private static class GlassfishWebSocketFilter extends WebSocketFilter {
        private final Mapper mapper;
        
        public GlassfishWebSocketFilter(final Mapper mapper,
                long wsTimeoutInSeconds) {
            super(wsTimeoutInSeconds);
            this.mapper = mapper;
        }

        @Override
        protected boolean doServerUpgrade(final FilterChainContext ctx,
                final HttpContent requestContent) throws IOException {
            return !WebSocketEngine.getEngine().upgrade(
                    ctx, requestContent, mapper);
        }
    }
}
