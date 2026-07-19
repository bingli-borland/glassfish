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


package com.sun.enterprise.v3.common;

import java.util.concurrent.locks.AbstractQueuedSynchronizer;

/**
 * Acts like a CountDownLatch except that it only requires a single signal to fire.
 * Because a latch is non-exclusive, it uses the shared acquire and release methods.
 *
 * @author Jerome Dochez
 */
public class BooleanLatch extends AbstractQueuedSynchronizer {
        public boolean isSignalled() { return getState() != 0; }

        public int tryAcquireShared(int ignore) {
            return isSignalled()? 1 : -1;
        }

        public boolean tryReleaseShared(int ignore) {
            setState(1);
            return true;
        }
    }
