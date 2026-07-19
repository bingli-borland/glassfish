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


package com.astra.enterprise.appclient.server.core.jws.servedcontent;

import java.io.IOException;
import java.net.URI;

/**
 *
 * @author tjquinn
 */
public interface Content {

    public enum State {
        AVAILABLE,
        UNAVAILABLE,
        SUSPENDED
    }

    public State state();

    public boolean isAvailable(final URI requestURI) throws IOException;

    public void suspend();

    public void resume();

    public void start();

    public void stop();
    
    public class Adapter implements Content {

        private State state = State.AVAILABLE;

        public State state() {
            return state;
        }

        public boolean isAvailable(final URI requestURI) throws IOException {
            return state == State.AVAILABLE;
        }

        public void suspend() {
            state = State.SUSPENDED;
        }

        public void resume() {
            state = State.AVAILABLE;
        }

        public void start() {
            state = State.AVAILABLE;
        }

        public void stop() {
            state = State.UNAVAILABLE;
        }
    }
}
