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


package com.sun.connector.cciblackbox;

import javax.resource.ResourceException;
import javax.resource.cci.IndexedRecord;
import javax.resource.cci.MappedRecord;

/**
 * This implementation class is used for creating IndexedRecord or MappedRecord
 * instances.
 */

public class CciRecordFactory implements javax.resource.cci.RecordFactory {

  public CciRecordFactory() {
  }

  public MappedRecord createMappedRecord(String recordName) throws ResourceException {
    throw new ResourceException("MappedRecord not supported.");
  }

  public IndexedRecord createIndexedRecord(String recordName) throws ResourceException {
    return new CciIndexedRecord(recordName);
  }

}
