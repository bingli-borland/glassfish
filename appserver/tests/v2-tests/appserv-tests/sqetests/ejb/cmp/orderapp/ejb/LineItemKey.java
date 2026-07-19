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


public final class LineItemKey implements java.io.Serializable {

    public Integer orderId;
    public int itemId;

    /**
     * @see Object#equals(Object)
     */
    public boolean equals(Object otherOb) {

        if (this == otherOb) {
            return true;
        }
        if (!(otherOb instanceof LineItemKey)) {
            return false;
        }
        LineItemKey other = (LineItemKey) otherOb;
        return (

        (orderId==null?other.orderId==null:orderId.equals(other.orderId))
        &&
        (itemId == other.itemId)

        );
    }

    /**
     * @see Object#hashCode()
     */
    public int hashCode() {
        return (

        (orderId==null?0:orderId.hashCode())
        ^
        ((int) itemId)

        );
    }

    /**
     * @see Object#toString()
     */
    public String toString() {
        return "" + orderId + "-" + itemId;
    }

}
