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


package com.astra.enterprise.contextpropagation.wireadapters.wls;

import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import com.astra.enterprise.contextpropagation.SerializableContextFactory.WLSContext;

public class MyWLSContext implements WLSContext {
    public long l;

    @Override
    public void writeContext(ObjectOutput out) throws IOException {
      out.writeLong(200L);
    }

    @Override
    public void readContext(ObjectInput in) throws IOException {
      l = in.readLong();
    }

  
}
