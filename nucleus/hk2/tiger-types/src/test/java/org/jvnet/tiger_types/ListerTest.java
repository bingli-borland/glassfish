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


package org.jvnet.tiger_types;

import junit.framework.TestCase;

import java.net.Proxy.Type;
import java.util.EnumSet;
import java.util.Set;

/**
 * @author Kohsuke Kawaguchi
 */
public class ListerTest extends TestCase {

    public EnumSet<Type> set;

    public void testEnumSet() throws Exception {
        Lister l = Lister.create(getClass().getDeclaredField("set").getGenericType());
        l.add(Type.HTTP);
        l.add(Type.SOCKS);
        Set col = (Set)l.toCollection();
        assertTrue(col instanceof EnumSet);
        assertTrue(col.contains(Type.HTTP));
    }
}
