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


package com.astra.enterprise.admin.amx.util.stringifier;

/**
 * Stringifies an object based on specified interfaces.
 */
public class InterfacesStringifier implements Stringifier {

    private final StringifierRegistry mRegistry;
    private final Class<?>[] mInterfaces;

    public InterfacesStringifier(Class[] interfaces) {
        this(StringifierRegistryImpl.DEFAULT, interfaces);
    }

    public InterfacesStringifier(StringifierRegistry registry, Class[] interfaces) {
        mRegistry = registry;
        mInterfaces = interfaces;
    }

    private <T> String stringifyAs(Object o, Class<T> theClass) {
        String result = null;
        if (theClass.isAssignableFrom(o.getClass())) {
            final Stringifier stringifier = mRegistry.lookup(theClass);
            if (stringifier != null) {
                result = stringifier.stringify(o);
            }
        }
        return (result);
    }

    @Override
    public String stringify(Object o) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < mInterfaces.length; ++i) {
            final Class<?> intf = mInterfaces[i];

            final String s = stringifyAs(o, intf);
            if (s != null) {
                result.append(intf.getName()).append(": ").append(s).append("\n");
            }
        }

        if (result.length() == 0) {
            return o.toString();
        }

        return result.toString();
    }
}
