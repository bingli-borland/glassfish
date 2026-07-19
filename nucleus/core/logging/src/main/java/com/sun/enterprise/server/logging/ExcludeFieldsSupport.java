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


package com.sun.enterprise.server.logging;

import java.util.BitSet;

/**
 * @author sanshriv
 *
 */
public class ExcludeFieldsSupport {
    
    static enum SupplementalAttribute {TID, USERID, ECID, TIME_MILLIS, LEVEL_VALUE};

    private BitSet excludeSuppAttrsBits = new BitSet();

    void setExcludeFields(String excludeFields) {
        excludeSuppAttrsBits.clear();
        if (excludeFields != null) {
            String[] fields = excludeFields.split(",");
            for (String field : fields) {
                if (field.equals("tid")) {
                    excludeSuppAttrsBits.set(SupplementalAttribute.TID.ordinal());
                } else if (field.equals("userId")) {
                    excludeSuppAttrsBits.set(SupplementalAttribute.USERID.ordinal());
                } else if (field.equals("ecid")) {
                    excludeSuppAttrsBits.set(SupplementalAttribute.ECID.ordinal());
                } else if (field.equals("timeMillis")) {
                    excludeSuppAttrsBits.set(SupplementalAttribute.TIME_MILLIS.ordinal());
                } else if (field.equals("levelValue")) {
                    excludeSuppAttrsBits.set(SupplementalAttribute.LEVEL_VALUE.ordinal());
                } 
            }
        } 
    }
    
    boolean isSet(SupplementalAttribute attr) {
        return excludeSuppAttrsBits.get(attr.ordinal());
    }

}
