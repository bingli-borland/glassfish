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


package com.sun.enterprise.v3.services.impl.monitor;

import org.glassfish.grizzly.Buffer;
import org.glassfish.grizzly.Connection;
import org.glassfish.grizzly.ConnectionProbe;
import org.glassfish.grizzly.IOEvent;
import org.glassfish.grizzly.Transport;

/**
 *
 * @author oleksiys
 */
public class ConnectionMonitor implements ConnectionProbe {
    private final GrizzlyMonitoring grizzlyMonitoring;
    private final String monitoringId;

    public ConnectionMonitor(GrizzlyMonitoring grizzlyMonitoring,
            String monitoringId, Transport transport) {
        this.grizzlyMonitoring = grizzlyMonitoring;
        this.monitoringId = monitoringId;
    }
    
    @Override
    public void onAcceptEvent(final Connection serverConnection,
            final Connection clientConnection) {
        final Object peerAddress = clientConnection.getPeerAddress();

        grizzlyMonitoring.getConnectionQueueProbeProvider().connectionAcceptedEvent(
                monitoringId, clientConnection.hashCode(),
                peerAddress.toString());
    }

    @Override
    public void onConnectEvent(final Connection connection) {
        grizzlyMonitoring.getConnectionQueueProbeProvider().connectionConnectedEvent(
                monitoringId, connection.hashCode(),
                connection.getPeerAddress().toString());
    }

    @Override
    public void onCloseEvent(Connection connection) {
        grizzlyMonitoring.getConnectionQueueProbeProvider().connectionClosedEvent(
                monitoringId, connection.hashCode());
    }

    @Override
    public void onBindEvent(Connection connection) {
    }

    @Override
    public void onReadEvent(Connection connection, Buffer data, int size) {
    }

    @Override
    public void onWriteEvent(Connection connection, Buffer data, long size) {
    }

    @Override
    public void onErrorEvent(Connection connection, Throwable error) {
    }

    @Override
    public void onIOEventReadyEvent(Connection connection, IOEvent ioEvent) {
    }

    @Override
    public void onIOEventEnableEvent(Connection connection, IOEvent ioEvent) {
    }

    @Override
    public void onIOEventDisableEvent(Connection connection, IOEvent ioEvent) {
    }

}
