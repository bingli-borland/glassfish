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


package com.sun.enterprise.util.cluster;

import java.io.*;
import java.util.*;

import javax.xml.bind.annotation.*;

/**
 * Request message to synchronize files.
 */
@XmlRootElement(name = "synchronize-files")
public final class SyncRequest {
    public SyncRequest() {
        files = new ArrayList<ModTime>();
    }

    /**
     * The server instance name.
     */
    @XmlElement(name = "instance")
    public String instance;

    /**
     * The directory to synchronize.
     */
    @XmlElement(name = "directory")
    public String dir;

    /**
     * The list of files the client has.
     */
    @XmlElement(name = "file", type = ModTime.class)
    public List<ModTime> files;

    /**
     * The file name and mod time.
     */
    public static class ModTime {
        public ModTime() {
        }

        public ModTime(String name, long time) {
            this.name = name;
            this.time = time;
        }

        @XmlElement(name = "name")
        public String name;

        @XmlElement(name = "time")
        public long time;
    }
}
