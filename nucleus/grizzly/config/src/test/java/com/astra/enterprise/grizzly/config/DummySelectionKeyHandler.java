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

import org.glassfish.grizzly.IOEvent;
import org.glassfish.grizzly.nio.DefaultSelectionKeyHandler;
import org.glassfish.grizzly.nio.NIOConnection;
import org.glassfish.grizzly.nio.SelectionKeyHandler;

import java.io.IOException;
import java.nio.channels.SelectionKey;

public class DummySelectionKeyHandler implements SelectionKeyHandler {

    private final SelectionKeyHandler delegate = new DefaultSelectionKeyHandler();

    @Override
    public void onKeyRegistered(SelectionKey key) {
        delegate.onKeyRegistered(key);
    }

    @Override
    public void onKeyDeregistered(SelectionKey key) {
        delegate.onKeyDeregistered(key);
    }

    @Override
    public boolean onProcessInterest(SelectionKey key, int interest) throws IOException {
        return delegate.onProcessInterest(key, interest);
    }

    @Override
    public void cancel(SelectionKey key) throws IOException {
        delegate.cancel(key);
    }

    @Override
    public NIOConnection getConnectionForKey(SelectionKey selectionKey) {
        return delegate.getConnectionForKey(selectionKey);
    }

    @Override
    public void setConnectionForKey(NIOConnection connection, SelectionKey selectionKey) {
        delegate.setConnectionForKey(connection, selectionKey);
    }

    @Override
    public int ioEvent2SelectionKeyInterest(IOEvent ioEvent) {
        return delegate.ioEvent2SelectionKeyInterest(ioEvent);
    }

    @Override
    public IOEvent selectionKeyInterest2IoEvent(int selectionKeyInterest) {
        return delegate.selectionKeyInterest2IoEvent(selectionKeyInterest);
    }

    @Override
    public IOEvent[] getIOEvents(int interest) {
        return delegate.getIOEvents(interest);
    }
}
