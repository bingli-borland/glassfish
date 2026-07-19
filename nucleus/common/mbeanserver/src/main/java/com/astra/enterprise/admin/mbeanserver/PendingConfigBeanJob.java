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


package com.astra.enterprise.admin.mbeanserver;

import org.jvnet.hk2.config.ConfigBean;
import java.util.concurrent.CountDownLatch;

/** used internally for the queue {@link PendindingConfigBeans} */
public final class PendingConfigBeanJob
{
    private final ConfigBean mConfigBean;

    private final CountDownLatch mLatch;

    public PendingConfigBeanJob(final ConfigBean cb, final CountDownLatch latch)
    {
        if (cb == null)
        {
            throw new IllegalArgumentException();
        }

        mConfigBean = cb;
        mLatch = latch;
    }

    public PendingConfigBeanJob(final ConfigBean cb, final boolean latch)
    {
        this(cb, latch ? new CountDownLatch(1) : null);
    }

    public PendingConfigBeanJob(final ConfigBean cb)
    {
        this(cb, null);
    }

    public ConfigBean getConfigBean()
    {
        return mConfigBean;
    }

    public CountDownLatch getCountDownLatch()
    {
        return mLatch;
    }

    public void releaseLatch()
    {
        if (mLatch != null)
        {
            mLatch.countDown();
        }
    }

    public void await() throws InterruptedException
    {
        if (mLatch != null)
        {
            mLatch.await();
        }
    }

}


















