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

package com.astra.enterprise.api.naming;

import java.util.List;
import org.jvnet.hk2.annotations.Contract;

/**
 * Identifies a class that implements a default resource. Typically, this class
 * is also annotated with NamespacePrefixes which allows
 * a caller to get the logical name for the resource. 
 * 
 * @author Tom Mueller
 */
@Contract
public interface DefaultResourceProxy {
    String getPhysicalName();
    String getLogicalName();
    
    static class Util {
        /*
         * This utility method is useful for obtaining the logical name for
         * the given physical name and a list of DefaultResourceProxies. If 
         * the physicalName is not found, then null is returned. 
         */
        public static String getLogicalName(List<DefaultResourceProxy> drps, String physicalName) {
            for (DefaultResourceProxy drp : drps) {
                if (drp.getPhysicalName().equals(physicalName)) {
                    return drp.getLogicalName();
                }
            }
            return null;
        }
    }
}
