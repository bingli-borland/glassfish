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


package com.astra.enterprise.sse.videoplayer;

import javax.faces.bean.ApplicationScoped;
import javax.inject.Singleton;

/**
 * @author Jitendra Kotamraju
 */
@Singleton
public class PlayingStatus {
    private String status = "pause";

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

}
