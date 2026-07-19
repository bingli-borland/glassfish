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


package com.sun.enterprise.tools.verifier;

import java.util.EventObject;

/**
 * <p/>
 * This listener interface is used for tests that need to be notified of the
 * verifier execution life cycle
 * </p>
 *
 * @author Jerome Dochez
 */
public interface VerifierEventsListener {

    /**
     * <p/>
     * Individual test completion notification event
     * </p>
     *
     * @param e event object which source is the result of the individual test
     */
    void testFinished(EventObject e);

    /**
     * <p/>
     * Notification that all tests pertinent to a verifier check manager have
     * been completed
     * </p>
     *
     * @param e event object which source is the check manager for the
     * completed tests
     */
    void allTestsFinished(EventObject e);
}
