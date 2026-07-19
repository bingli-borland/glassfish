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


package amxtest;

import org.testng.annotations.*;
import org.testng.Assert;

import javax.management.ObjectName;

import java.lang.Exception;
import java.lang.reflect.Method;
import java.util.Set;
import java.util.*;
import java.util.Map;
import java.util.List;
import java.util.HashMap;
import java.util.ArrayList;

import com.astra.enterprise.admin.amx.core.*;
import com.astra.enterprise.admin.amx.base.*;
import com.astra.enterprise.admin.amx.config.*;
import com.astra.enterprise.admin.amx.monitoring.*;
import com.astra.enterprise.admin.amx.util.CollectionUtil;
import com.astra.enterprise.admin.amx.util.ExceptionUtil;
import com.astra.enterprise.admin.amx.util.MapUtil;
import com.astra.enterprise.admin.amx.logging.Logging;
import com.astra.enterprise.admin.amx.annotation.*;

/** 
 */
//@Test(groups={"amx"}, description="AMXProxy tests", sequential=false, threadPoolSize=5)
@Test(
    sequential=false, threadPoolSize=10,
    groups =
    {
        "amx"
    },
    description = "test varioius miscellaneous AMX feature"
)
public final class AMXOtherTests extends AMXTestBase
{
    public AMXOtherTests()
    {
    }
    
    @Test
    public void testVariousGetters()
    {
        final RuntimeRoot runtimeRoot = getDomainRootProxy().getRuntime();
        final Map<String,ServerRuntime>  serverRuntimes = runtimeRoot.getServerRuntime();
    }
    
}




































