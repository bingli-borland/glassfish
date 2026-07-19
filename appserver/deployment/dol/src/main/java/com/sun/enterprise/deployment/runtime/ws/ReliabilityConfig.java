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


package com.sun.enterprise.deployment.runtime.ws;

/**
 * @author Rama Pulavarthi
 */
public class ReliabilityConfig {
    String inactivityTimeout;
    String baseRetransmissionInterval;
    String retransmissionExponentialBackoff;
    String acknowledgementInterval;
    String sequenceExpiration;
    String bufferRetryCount;
    String bufferRetryDelay;

    public String getInactivityTimeout() {
        return inactivityTimeout;
    }

    public void setInactivityTimeout(String inactivityTimeout) {
        this.inactivityTimeout = inactivityTimeout;
    }

    public String getBaseRetransmissionInterval() {
        return baseRetransmissionInterval;
    }

    public void setBaseRetransmissionInterval(String baseRetransmissionInterval) {
        this.baseRetransmissionInterval = baseRetransmissionInterval;
    }

    public String getRetransmissionExponentialBackoff() {
        return retransmissionExponentialBackoff;
    }

    public void setRetransmissionExponentialBackoff(String retransmissionExponentialBackoff) {
        this.retransmissionExponentialBackoff = retransmissionExponentialBackoff;
    }

    public String getAcknowledgementInterval() {
        return acknowledgementInterval;
    }

    public void setAcknowledgementInterval(String acknowledgementInterval) {
        this.acknowledgementInterval = acknowledgementInterval;
    }

    public String getSequenceExpiration() {
        return sequenceExpiration;
    }

    public void setSequenceExpiration(String sequenceExpiration) {
        this.sequenceExpiration = sequenceExpiration;
    }

    public String getBufferRetryCount() {
        return bufferRetryCount;
    }

    public void setBufferRetryCount(String bufferRetryCount) {
        this.bufferRetryCount = bufferRetryCount;
    }

    public String getBufferRetryDelay() {
        return bufferRetryDelay;
    }

    public void setBufferRetryDelay(String bufferRetryDelay) {
        this.bufferRetryDelay = bufferRetryDelay;
    }

}
