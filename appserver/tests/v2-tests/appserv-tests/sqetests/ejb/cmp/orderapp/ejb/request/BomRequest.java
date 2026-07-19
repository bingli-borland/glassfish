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


package request;

import java.io.Serializable;


public class BomRequest implements Serializable {

    public String bomPartNumber;
    public int bomRevision;
    public String partNumber;
    public int revision;

    public BomRequest(String bomPartNumber, int bomRevision,
            String partNumber, int revision) {

        this.bomPartNumber = bomPartNumber;
        this.bomRevision = bomRevision;
        this.partNumber = partNumber;
        this.revision = revision;
    }
}
