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


package com.astra.enterprise.admin.amx.impl.mbean;

import com.astra.enterprise.admin.amx.core.Util;

import com.astra.enterprise.admin.amx.core.AMXProxy;
import com.astra.enterprise.admin.amx.base.Query;
import com.astra.enterprise.admin.amx.util.jmx.JMXUtil;
import com.astra.enterprise.admin.amx.util.jmx.ObjectNameQueryImpl;
import com.astra.enterprise.admin.amx.util.SetUtil;
import com.astra.enterprise.admin.amx.util.RegexUtil;
import com.astra.enterprise.admin.amx.util.CollectionUtil;

import javax.management.ObjectName;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.management.MBeanInfo;
import com.astra.enterprise.admin.amx.core.proxy.AMXProxyHandler;
import com.astra.enterprise.admin.amx.core.proxy.ProxyFactory;

/**
 */
public class QueryMgrImpl extends AMXImplBase // implements Query
{

    public QueryMgrImpl(final ObjectName parentObjectName) {
        super(parentObjectName, Query.class);
    }

    public ObjectName[] queryProps(final String props) {
        return queryPattern(Util.newObjectNamePattern(getJMXDomain(), props));
    }

    public ObjectName[] queryTypes(final Set<String> types)
            throws IOException {
        final Set<ObjectName> result = new HashSet<ObjectName>();

        for (final ObjectName objectName : queryAll()) {
            if (types.contains(Util.getTypeProp(objectName))) {
                result.add(objectName);
            }
        }

        return asArray(result);
    }

    public ObjectName[] queryType(final String type) {
        return queryProps(Util.makeTypeProp(type));
    }

    public ObjectName[] queryName(final String name) {
        return queryProps(Util.makeNameProp(name));
    }

    public ObjectName[] queryPattern(final ObjectName pattern) {
        return asArray(JMXUtil.queryNames(getMBeanServer(), pattern, null));
    }

    /**
    @return Set<ObjectName> containing all items that have the matching type and name
     */
    public ObjectName[] queryTypeName(
            final String type,
            final String name) {
        return queryProps(Util.makeRequiredProps(type, name));
    }

    private static String[] convertToRegex(String[] wildExprs) {
        String[] regexExprs = null;

        if (wildExprs != null) {
            regexExprs = new String[wildExprs.length];

            for (int i = 0; i < wildExprs.length; ++i) {
                final String expr = wildExprs[i];

                final String regex = expr == null ? null : RegexUtil.wildcardToJavaRegex(expr);

                regexExprs[i] = regex;
            }
        }
        return (regexExprs);
    }

    private Set<ObjectName> matchWild(
            final Set<ObjectName> candidates,
            final String[] wildKeys,
            final String[] wildValues) {
        final String[] regexNames = convertToRegex(wildKeys);
        final String[] regexValues = convertToRegex(wildValues);

        final ObjectNameQueryImpl query = new ObjectNameQueryImpl();
        final Set<ObjectName> resultSet = query.matchAll(candidates, regexNames, regexValues);

        return resultSet;
    }

    public ObjectName[] queryWildAll(
            final String[] wildKeys,
            final String[] wildValues) {
        final ObjectName[] candidates = queryAll();
        final Set<ObjectName> candidatesSet = SetUtil.newSet(candidates);

        return asArray(matchWild(candidatesSet, wildKeys, wildValues));
    }

    public ObjectName[] queryAll() {
        final ObjectName pat = Util.newObjectNamePattern(getJMXDomain(), "");

        final Set<ObjectName> names = JMXUtil.queryNames(getMBeanServer(), pat, null);

        return asArray(names);
    }

    private final ObjectName[] asArray(final Set<ObjectName> items) {
        return CollectionUtil.toArray(items, ObjectName.class);
    }

    public ObjectName[] getGlobalSingletons() {
        final ObjectName[] all = queryAll();
        final List<ObjectName> globalSingletons = new ArrayList<ObjectName>();

        final ProxyFactory proxyFactory = getProxyFactory();
        for (final ObjectName candidate : all) {
            final MBeanInfo mbeanInfo = proxyFactory.getMBeanInfo(candidate);
            if (mbeanInfo != null && AMXProxyHandler.globalSingleton(mbeanInfo)) {
                globalSingletons.add(candidate);
            }
        }

        return CollectionUtil.toArray(globalSingletons, ObjectName.class);
    }

    public ObjectName getGlobalSingleton(final String type) {
        final ObjectName[] gs = getGlobalSingletons();
        for (final ObjectName objectName : gs) {
            if (Util.getTypeProp(objectName).equals(type)) {
                return objectName;
            }
        }
        return null;
    }

    public ObjectName[] queryDescendants(final ObjectName parentObjectName) {
        final AMXProxy parent = getProxyFactory().getProxy(parentObjectName);

        final List<AMXProxy> items = ParentChildren.hierarchy(parent).asList();

        return Util.toObjectNamesArray(items);
    }
}













