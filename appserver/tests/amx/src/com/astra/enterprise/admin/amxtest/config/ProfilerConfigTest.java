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

import com.sun.appserv.management.base.Util;
import com.sun.appserv.management.config.JavaConfig;
import com.sun.appserv.management.config.ProfilerConfig;
import com.sun.appserv.management.config.ProfilerConfigKeys;
import com.sun.appserv.management.util.jmx.JMXUtil;
import com.astra.enterprise.admin.amxtest.AMXTestBase;

import java.util.HashMap;
import java.util.Map;

/**
 */
public final class ProfilerConfigTest
        extends AMXTestBase {
    private static final String NATIVE_LIBRARY_PATH = "a/b/c";
    private static final String CLASSPATH = "/foo/bar";

    private static Map<String, String>
    getOptional() {
        final Map<String, String> optional = new HashMap<String, String>();
        optional.put(ProfilerConfigKeys.NATIVE_LIBRARY_PATH_KEY, NATIVE_LIBRARY_PATH);
        optional.put(ProfilerConfigKeys.CLASSPATH_KEY, CLASSPATH);
        optional.put(ProfilerConfigKeys.ENABLED_KEY, "false");
        return optional;
    }

    public ProfilerConfigTest() {
        if (checkNotOffline("testIllegalCreate")) {
            ensureDefaultInstance(getConfigConfig().getJavaConfig());
        }
    }

    public static ProfilerConfig
    ensureDefaultInstance(final JavaConfig javaConfig) {
        ProfilerConfig prof = javaConfig.getProfilerConfig();
        if (prof == null) {
            final String NAME = "profiler";

            prof = javaConfig.createProfilerConfig(NAME, getOptional());
            assert prof != null;
        }

        return prof;
    }

    private void
    testGetters(final ProfilerConfig prof) {
        assert (prof.getClasspath() != null);
        prof.setClasspath(prof.getClasspath());

        assert (prof.getNativeLibraryPath() != null);
        prof.setNativeLibraryPath(prof.getNativeLibraryPath());

        assert (prof.getJVMOptions() != null);
        prof.setJVMOptions(prof.getJVMOptions());

        prof.setEnabled(prof.getEnabled());
    }

    public synchronized void
    testCreateRemoveProfiler()
            throws Exception {
        if (checkNotOffline("testIllegalCreate")) {
            ensureDefaultInstance(getConfigConfig().getJavaConfig());

            final JavaConfig javaConfig = getConfigConfig().getJavaConfig();

            javaConfig.removeProfilerConfig();
            assert javaConfig.getProfilerConfig() == null :
                    "Can't remove ProfilerConfig from " +
                            JMXUtil.toString(Util.getObjectName(javaConfig));

            ensureDefaultInstance(javaConfig);
            assert javaConfig.getProfilerConfig() != null;
            Util.getExtra(javaConfig.getProfilerConfig()).getMBeanInfo();

            testGetters(javaConfig.getProfilerConfig());

            javaConfig.removeProfilerConfig();
            ensureDefaultInstance(javaConfig);
            assert javaConfig.getProfilerConfig() != null;
            Util.getExtra(javaConfig.getProfilerConfig()).getMBeanInfo();
            testGetters(javaConfig.getProfilerConfig());
        }
    }
}


