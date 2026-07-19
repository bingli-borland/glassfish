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


package com.sun.enterprise.admin.util;

import javax.xml.bind.DatatypeConverter;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author mmares
 */
public class CachedCommandModelTest {
    
    public CachedCommandModelTest() {
    }
    
    public static CachedCommandModel createBeateles() {
        CachedCommandModel result = new CachedCommandModel("TheBeatles");
        result.dashOk = true;
        CommandModelData.ParamModelData prm = new CommandModelData.ParamModelData("Lennon", String.class, false, "John Winston Ono Lennon", "J", false, null);
        prm.param._primary = true;
        prm.param._multiple = true;
        result.add(prm);
        result.add(new CommandModelData.ParamModelData("McCartney", String.class, false, null, "P", false, "Paul"));
        result.add(new CommandModelData.ParamModelData("Harrison", String.class, false, null, "G", false, null));
        result.add(new CommandModelData.ParamModelData("Starr", String.class, true, null, null, false, "Ringo"));
        return result;
    }
    
    @Test
    public void testETag() {
        CachedCommandModel beatles1 = createBeateles();
        assertNotNull(beatles1.getETag());
        assertFalse(beatles1.getETag().isEmpty());
        CachedCommandModel beatles2 = createBeateles();
        assertEquals(beatles1.getETag(), beatles2.getETag());
        CachedCommandModel beatles3 = createBeateles();
        beatles3.add(new CommandModelData.ParamModelData("Sutcliffe", String.class, true, "R.I.P.", null, true, "Stuart"));
        assertFalse(beatles1.getETag().equals(beatles3.getETag()));
        CachedCommandModel beatles4 = createBeateles();
        beatles4.dashOk = false;
        assertFalse(beatles1.getETag().equals(beatles4.getETag()));
    }
}
