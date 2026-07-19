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


package com.sun.enterprise.admin.util.cache;

import com.sun.enterprise.security.store.AsadminSecurityUtil;
import java.io.File;
import static org.junit.Assert.assertEquals;
import org.junit.Test;

/**
 *
 * @author mmares
 */
public class AdminCacheWeakReferenceTest extends AdminCacheTstBase {
    
    public AdminCacheWeakReferenceTest() {
        super(AdminCacheWeakReference.getInstance());
    }
    
    @Test
    public void testWithFileDelete() {
        if (isSkipThisTest()) {
            System.out.println(this.getClass().getName() + ".testWithFileDelete(): Must skip this unit test, because something is wrong with file cache writing during build");
        } else {
            System.out.println(this.getClass().getName() + ".testWithFileDelete()");
        }
        String floyd1 = "Wish You Were Here";
        String floyd1Key = TEST_CACHE_COTEXT + "Pink.Floyd.1";
        getCache().put(floyd1Key, floyd1);
        String holder = getCache().get(floyd1Key, String.class); //To be shure that it stay in memory
        assertEquals(floyd1, holder);
        recursiveDelete(new File(AsadminSecurityUtil.getDefaultClientDir(), TEST_CACHE_COTEXT));
        assertEquals(floyd1, getCache().get(floyd1Key, String.class));
        System.out.println(this.getClass().getName() + ".testWithFileDelete(): Done");
    }
    
}
