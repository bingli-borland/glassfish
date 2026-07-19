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


package com.astra.enterprise.admin.payload;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;

/**
 * Implementation of a Payload.Inbound that works with InputStreams
 * 
 * Usage is like this:
 *
 *      CommandRunner.CommandInvocation ci =
 *              commandRunner.getCommandInvocation("some-command", areport, theSubject);
 *      InputStreamPayload in = new InputStreamInboundPayload();
 *      // get an InputStream is from somewhere
 *      in.addStream("someoption", is)
 *      // get another InputStream for the operand
 *      in.addStream("DEFAULT", is)
 *      ParameterMap map = new ParameterMap();
 *      // populate map with other options
 *      ci.inbound(in).parameters(map).execute();
 *
 * @author Tom Mueller
 */
public class InputStreamInboundPayload extends PayloadImpl.Inbound {
    private Map<String,InputStream> args = new HashMap<String,InputStream>();

    public void addStream(String name, InputStream is) {
        args.put(name, is);
    }

    @Override
    public Iterator<com.astra.enterprise.api.admin.Payload.Part> parts() {
        return new Iterator<com.astra.enterprise.api.admin.Payload.Part>() {

            private Iterator<Map.Entry<String,InputStream>> argiter = args.entrySet().iterator();

            @Override
            public boolean hasNext() {
                return argiter.hasNext();
            }

            @Override
            public com.astra.enterprise.api.admin.Payload.Part next() {
                Map.Entry<String,InputStream> e = argiter.next();
                Properties props = new Properties();
                props.setProperty("data-request-type", "file-xfer");
                props.setProperty("data-request-name", e.getKey());
                return PayloadImpl.Part.newInstance("application/binary", e.getKey(), props, e.getValue());
            }

            @Override
            public void remove() {
                throw new UnsupportedOperationException();
            }
        };
    }
}
