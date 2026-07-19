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


package samples.ejb.bmp.robean.ejb;

public class PKString implements java.io.Serializable {
    public String pkString = null;

    public PKString() {
    }

    public PKString(String pkString) {
        this.pkString = pkString;
    }

    public String getPK() {
        return pkString;
    }

    public int hashCode() {
        return pkString.hashCode();
    }

    public boolean equals(Object other) {
        if (other instanceof PKString) {
            return ((PKString) other).pkString.equals(pkString);
        }
        return false;
    }
}
