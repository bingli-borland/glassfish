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


/*
 * ResourceDeployer.java
 *
 * Created on December 12, 2003, 12:35 PM
 */

package com.astra.enterprise.resources.api;

import org.jvnet.hk2.config.types.Property;

/**
 * @author Rob Ruyak
 */
public abstract class GlobalResourceDeployer {

    /**
     * Return an the element property names as an array of strings.
     *
     * @param props An array of ElementProperty objects.
     * @return The names within the element as an array of strings.
     */
    String[] getPropNamesAsStrArr(Property[] props) {
        if (props == null) {
            return null;
        } else {
            String[] result = new String[props.length];
            for (int i = 0; i < props.length; i++) {
                result[i] = props[i].getName();
            }
            return result;
        }
    }

    /**
     * Return an the element property values as an array of strings.
     *
     * @param props An array of ElementProperty objects.
     * @return The values within the element as an array of strings.
     */
    String[] getPropValuesAsStrArr(Property[] props) {
        if (props == null) {
            return null;
        } else {
            String[] result = new String[props.length];
            for (int i = 0; i < props.length; i++) {
                result[i] = props[i].getValue();
            }
            return result;
        }
    }
}
