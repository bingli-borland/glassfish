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


package com.astra.enterprise.appclient.client.acc;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.jar.Attributes;
import com.astra.enterprise.api.deployment.archive.ReadableArchive;
import org.glassfish.hk2.api.ServiceLocator;

/**
 *
 * @author tjquinn
 */
public class JWSFacadeLaunchable extends FacadeLaunchable {

    public JWSFacadeLaunchable(ServiceLocator habitat, ReadableArchive facadeClientRA, Attributes mainAttrs, ReadableArchive clientRA, String mainClassNameToLaunch) throws IOException {
        super(habitat, facadeClientRA, mainAttrs, clientRA, mainClassNameToLaunch, null);
    }

    public JWSFacadeLaunchable(ServiceLocator habitat, Attributes mainAttrs, ReadableArchive facadeRA) throws IOException, URISyntaxException {
        super(habitat, mainAttrs, facadeRA, null);
    }

    @Override
    public String getAnchorDir() {
        throw new UnsupportedOperationException("getAnchorDir not yet supported during Java Web Start launches");
    }




}
