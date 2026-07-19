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


package dataregistry;


public final class PartKey implements java.io.Serializable {

    public String partNumber;
    public int revision;

    /**
     * @see Object#equals(Object)
     */
    public boolean equals(Object otherOb) {

        if (this == otherOb) {
            return true;
        }
        if (!(otherOb instanceof PartKey)) {
            return false;
        }
        PartKey other = (PartKey) otherOb;
        return (

        (partNumber==null?other.partNumber==null:partNumber.equals(other.partNumber))
        &&
        (revision == other.revision)

        );
    }

    /**
     * @see Object#hashCode()
     */
    public int hashCode() {
        return (

        (partNumber==null?0:partNumber.hashCode())
        ^
        ((int) revision)

        );
    }

    /**
     * @see Object#toString()
     */
    public String toString() {
        return partNumber + " rev" + revision;
    }

}
