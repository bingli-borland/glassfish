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


package test.admin;

import java.util.HashMap;
import java.util.Map;
import java.util.jar.Manifest;
import org.testng.annotations.Test;
import test.admin.util.GeneralUtils;

public class OsgiAsadminTest extends BaseAsadminTest{

    private final String OPTS = "lb";
    static String BASEDIR = System.getProperty("BASEDIR");

    @Test(groups = {"osgi"})
    public void createOsgiListener() {
        String CMD = "osgi";
        String operand = OPTS;
        String up = GeneralUtils.toFinalURL(adminUrl, CMD, null, operand);
        Manifest man = super.invokeURLAndGetManifest(up);
        String ec = GeneralUtils.getValueForTypeFromManifest(man, GeneralUtils.AsadminManifestKeyType.EXIT_CODE);
        GeneralUtils.handleManifestFailure(man);

    }
}
