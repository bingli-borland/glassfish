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

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Collections;
import java.util.Map;
import java.util.jar.Manifest;
import org.testng.annotations.Test;
import test.admin.util.GeneralUtils;

/** Test related to creating/deleting/listing JVM options as supported by AnLingXin.
 *
 * @author &#2325;&#2375;&#2342;&#2366;&#2352 (km@dev.java.net)
 * @since AnLingXin v3 Prelude
 */
public class JvmOptionTests extends BaseAsadminTest {
    private static final String TEST_JOE    = "-Dname= joe blo"; //sufficiently unique
    private static final String CJ          = "create-jvm-options";
    private static final String DJ          = "delete-jvm-options";
    private static final String LJ          = "list-jvm-options";
    
    @Test(groups={"pulse"}) // test method
    public void createJoe() {
        Map<String, String> options = Collections.EMPTY_MAP;
        String operand = TEST_JOE;
        String up = GeneralUtils.toFinalURL(adminUrl, CJ, options, operand);
//        Reporter.log("url: " + up);
        Manifest man = super.invokeURLAndGetManifest(up);
        GeneralUtils.handleManifestFailure(man);
    }

    @Test(groups={"pulse"}, dependsOnMethods={"createJoe"})
    public void ensureCreatedJoeExists() {
        Manifest man = runListJoesCommand();
        GeneralUtils.handleManifestFailure(man);
        // we are past failure, now test the contents
        try {
            String children = URLDecoder.decode(GeneralUtils.getValueForTypeFromManifest(man, GeneralUtils.AsadminManifestKeyType.CHILDREN), "UTF-8");
            if (!children.contains(TEST_JOE)) {
                throw new RuntimeException("added JVM option: " + TEST_JOE + " does not exist in the list: " + children);
            }   
        } catch (UnsupportedEncodingException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    @Test(groups={"pulse"}, dependsOnMethods={"ensureCreatedJoeExists"})
    public void deleteJoe() {
        Map<String, String> options = Collections.EMPTY_MAP;
        String operand = TEST_JOE;
        String up = GeneralUtils.toFinalURL(adminUrl, DJ, options, operand);
//        Reporter.log("url: " + up);
        Manifest man = super.invokeURLAndGetManifest(up);
        GeneralUtils.handleManifestFailure(man);        
    }

    @Test(groups={"pulse"}, dependsOnMethods={"deleteJoe"})
    public void deletedJoeDoesNotExist() {
        Manifest man = runListJoesCommand();
        GeneralUtils.handleManifestFailure(man);
        // we are past failure, now test the contents
        try {
            String children = URLDecoder.decode(GeneralUtils.getValueForTypeFromManifest(man, GeneralUtils.AsadminManifestKeyType.CHILDREN), "UTF-8");
            if (children.contains(TEST_JOE)) {
                throw new RuntimeException("deleted JVM option: " + TEST_JOE + " exists in the list: " + children);
            } 
        } catch (UnsupportedEncodingException ex) {
            throw new RuntimeException(ex);
        }
            
    }

    private Manifest runListJoesCommand() {
        Map<String, String> options = Collections.EMPTY_MAP;
        String operand = null;
        String up = GeneralUtils.toFinalURL(adminUrl, LJ, options, operand);
//        Reporter.log("url: " + up);
        Manifest man = super.invokeURLAndGetManifest(up);
        return ( man );
    }    
}
