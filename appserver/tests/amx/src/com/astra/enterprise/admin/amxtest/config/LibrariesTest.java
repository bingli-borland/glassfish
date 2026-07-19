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


package com.astra.enterprise.admin.amxtest.config;

import com.sun.appserv.management.base.AMX;
import com.sun.appserv.management.base.Util;
import com.sun.appserv.management.config.Libraries;
import com.sun.appserv.management.util.misc.GSetUtil;
import com.astra.enterprise.admin.amxtest.AMXTestBase;

import javax.management.ObjectName;
import java.util.Set;


/**
 */
public final class LibrariesTest
        extends AMXTestBase {
    public LibrariesTest() {
    }

    private final Set<String> READ_ONLY_LIBRARIES =
            GSetUtil.newUnmodifiableStringSet(
                    "MEjbApp", "__ejb_container_timer_app", "__JWSappclients");

    // see bug#6323557 "admin GUI becomes non-responsive after adding a library"
    private final Set<String> DONT_TEST_LIBRARIES =
            GSetUtil.newUnmodifiableStringSet("admingui");

    private static final String TEST_LIBS = "/foo:/bar";

    /**
     public void
     testGUIHang()
     {
     final String[]   TEST_LIBS   = new String[] { "/foo", "/bar" };
     final ObjectName    objectName  = Util.newObjectName( "amx:j2eeType=X-WebModuleConfig,name=admingui" );
     final WebModuleConfig   cfg = getProxyFactory().getProxy( objectName );
     <p/>
     final String[]  saveLibs    = cfg.getLibraries();
     assert( saveLibs != null );
     <p/>
     final String[]  testLibs    = ArrayUtil.newArray( saveLibs, TEST_LIBS );
     try
     {
     cfg.setLibraries( testLibs );
     }
     finally
     {
     cfg.setLibraries( saveLibs );
     }
     }
     */

    public void
    testLibraries() {
        final Set<Libraries> all = getTestUtil().getAllAMX(Libraries.class);

        for (final Libraries l : all) {
            final AMX amx = (AMX) l;

            if (DONT_TEST_LIBRARIES.contains(amx.getName())) {
                continue;
            }

            final ObjectName objectName = Util.getObjectName(amx);

            final String saveLibs = l.getLibraries();
            assert (saveLibs != null);

            final String testLibs = TEST_LIBS;
            try {
                l.setLibraries(testLibs);
            }
            catch (Exception e) {
                if (!READ_ONLY_LIBRARIES.contains(((AMX) l).getName())) {
                    warning("Couldn't change Libraries Attribute for " + objectName +
                            " (probably read-only, though not advertised as such)");
                }
            }
            finally {
                l.setLibraries( saveLibs );
		    }
		    
		}
	}
 
}


