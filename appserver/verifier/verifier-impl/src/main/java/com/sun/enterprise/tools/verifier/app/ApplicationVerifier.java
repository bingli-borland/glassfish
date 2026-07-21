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


package com.sun.enterprise.tools.verifier.app;

import com.sun.enterprise.deployment.Application;
import com.astra.enterprise.deployment.common.Descriptor;
import com.sun.enterprise.tools.verifier.BaseVerifier;
import com.sun.enterprise.tools.verifier.CheckMgr;
import com.sun.enterprise.tools.verifier.VerifierFrameworkContext;

/**
 * @author Vikas Awasthi
 */
public class ApplicationVerifier extends BaseVerifier {

    private Application application = null;

    public ApplicationVerifier(VerifierFrameworkContext verifierFrameworkContext) {
        this.verifierFrameworkContext = verifierFrameworkContext;
        this.application = verifierFrameworkContext.getApplication();
    }

    /**
     * Responsible for running application based verifier tests on the the web archive.
     * Called from runVerifier in {@link BaseVerifier} class.
     *
     * @throws Exception
     */
    public void verify() throws Exception {
        if (areTestsNotRequired(verifierFrameworkContext.isApp()) &&
                areTestsNotRequired(verifierFrameworkContext.isPersistenceUnits()))
            return;
        preVerification();
        if(verifierFrameworkContext.isPortabilityMode())
            application.setClassLoader(context.getClassLoader());
        CheckMgr checkMgrImpl = new AppCheckMgrImpl(verifierFrameworkContext);
        verify(application, checkMgrImpl);
    }

    public Descriptor getDescriptor() {
        return application;
    }

    protected ClassLoader createClassLoader() {
        return application.getClassLoader();
    }

    /**
     * @return String archive base
     */
    protected String getArchiveUri() {
        return verifierFrameworkContext.getJarFileName();
    }

    protected String[] getDDString() {
        String dd[] = {"META-INF/sun-application.xml", // NOI18N
                       "META-INF/application.xml", 
                       "META-INF/astra-application.xml"}; // NOI18N
        return dd;
    }

    protected String getClassPath() {
        return null;
    }
}
