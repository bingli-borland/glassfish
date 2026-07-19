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


package com.sun.enterprise.resource;

import com.sun.enterprise.resource.allocator.ResourceAllocator;

/**
 * ResourceHandle with state related to assoc-with-thread pool
 *
 * @author Jagadish Ramu
 */
public class AssocWithThreadResourceHandle extends ResourceHandle{

    private boolean associated_ = false;
    private long threadId_;
    private boolean dirty_;

    public AssocWithThreadResourceHandle(Object resource, ResourceSpec spec, ResourceAllocator alloc,
                                         ClientSecurityInfo info) {
        super(resource, spec, alloc, info);
    }

    public boolean isDirty() {
        return dirty_;
    }

    public void setDirty() {
        dirty_ = true;
    }

    public boolean isAssociated() {
        return associated_;
    }

    public void setAssociated( boolean flag ) {
        associated_ = flag;
    }

    public long getThreadId() {
        return threadId_;
    }

    public void setThreadId( long threadId ) {
        threadId_ = threadId;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object other) {
        // The equals method for the subclass just return the result of invoking super.equals()
        return super.equals(other);
    }
    
}
