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


package com.astra.enterprise.ha.common;

/**
 * @author Mahesh Kannan
 */
public class HACookieManager {
    
    private static final HACookieManager _manager = new HACookieManager();

    private static InheritableThreadLocal<HACookieInfo> _haCookieInfo
        = new InheritableThreadLocal<HACookieInfo>() {

        @Override
        protected HACookieInfo childValue(HACookieInfo parentValue) {
            return (parentValue != null)
                ? new HACookieInfo(parentValue.getNewReplicaCookie(), parentValue.getOldReplicaCookie())
                : new HACookieInfo(null, null);
        }

        @Override
        protected HACookieInfo initialValue() {
            return new HACookieInfo(null, null);
        }
    };

    public static HACookieInfo getCurrent() {
        return _haCookieInfo.get();
    }

    public static HACookieInfo setCurrrent(HACookieInfo info) {
        HACookieInfo oldInfo = _haCookieInfo.get();
        _haCookieInfo.set(info);

        return oldInfo;
    }

    public static HACookieInfo reset() {
        _haCookieInfo.get().reset();
        return _haCookieInfo.get();
    }

}
