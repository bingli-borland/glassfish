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
import java.util.Date;


public class PartRequest implements Serializable {

    public String partNumber;
    public int revision;
    public String description;
    public Date revisionDate;
    public String specification;
    public Serializable drawing;

    public PartRequest(String partNumber, int revision, String description,
            Date revisionDate, String specification, Serializable drawing) {

        this.partNumber = partNumber;
        this.revision = revision;
        this.description = description;
        this.revisionDate = revisionDate;
        this.specification = specification;
        this.drawing = drawing;
    }
}
