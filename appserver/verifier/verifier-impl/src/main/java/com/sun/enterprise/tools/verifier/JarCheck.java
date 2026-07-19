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

import com.astra.enterprise.deployment.common.Descriptor;


/**
 * All classes responsible for performing compliance tests on an J2EE architecture
 * like web applications or connectors implement this interface to be called by
 * the verifier harness. Classes with such a responsibility are called managers
 * in the verifier harness.
 *
 * @author Jerome Dochez
 */
public interface JarCheck {

    /**
     * <p/>
     * Entry point to perform all tests pertinent to this implemented
     * architecture on a J2EE archive file (ear, war, rar...)
     * </p>
     *
     * @param descriptor descriptor instance for the J2EE
     *                   archive to test
     */
    void check(Descriptor descriptor) throws Exception;
    
}
