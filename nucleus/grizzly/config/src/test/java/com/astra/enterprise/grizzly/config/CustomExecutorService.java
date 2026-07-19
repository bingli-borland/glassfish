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


package com.astra.enterprise.grizzly.config;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.*;
import com.astra.enterprise.grizzly.config.dom.NetworkListener;
import com.astra.enterprise.grizzly.config.dom.ThreadPool;
import org.glassfish.hk2.api.ServiceLocator;

/**
 * Custom {@link ExecutorService} implementation.
 * 
 * @author Alexey Stashok
 */
public class CustomExecutorService implements ExecutorService, ConfigAwareElement<ThreadPool> {
    private ExecutorService internalExecutorService;
    

    @Override
    public void configure(ServiceLocator habitat, NetworkListener networkListener,
            ThreadPool configuration) {
        internalExecutorService = new ThreadPoolExecutor(
                toInt(configuration.getMinThreadPoolSize()),
                toInt(configuration.getMaxThreadPoolSize()),
                toInt(configuration.getIdleThreadTimeoutSeconds()),
                TimeUnit.SECONDS,
                toInt(configuration.getMaxQueueSize()) >= 0 ?
                new LinkedBlockingQueue<Runnable>(toInt(configuration.getMaxQueueSize())) :
                new LinkedTransferQueue<Runnable>());
        
    }
    
    @Override
    public void shutdown() {
        internalExecutorService.shutdown();
    }

    @Override
    public List<Runnable> shutdownNow() {
        return internalExecutorService.shutdownNow();
    }

    @Override
    public boolean isShutdown() {
        return internalExecutorService.isShutdown();
    }

    @Override
    public boolean isTerminated() {
        return internalExecutorService.isTerminated();
    }

    @Override
    public boolean awaitTermination(long timeout, TimeUnit unit) throws InterruptedException {
        return internalExecutorService.awaitTermination(timeout, unit);
    }

    @Override
    public <T> Future<T> submit(Callable<T> task) {
        return internalExecutorService.submit(task);
    }

    @Override
    public <T> Future<T> submit(Runnable task, T result) {
        return internalExecutorService.submit(task, result);
    }

    @Override
    public Future<?> submit(Runnable task) {
        return internalExecutorService.submit(task);
    }

    @Override
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> tasks) throws InterruptedException {
        return internalExecutorService.invokeAll(tasks);
    }

    @Override
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> tasks, long timeout, TimeUnit unit) throws InterruptedException {
        return internalExecutorService.invokeAll(tasks, timeout, unit);
    }

    @Override
    public <T> T invokeAny(Collection<? extends Callable<T>> tasks) throws InterruptedException, ExecutionException {
        return internalExecutorService.invokeAny(tasks);
    }

    @Override
    public <T> T invokeAny(Collection<? extends Callable<T>> tasks, long timeout, TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
        return internalExecutorService.invokeAny(tasks, timeout, unit);
    }

    @Override
    public void execute(Runnable command) {
        internalExecutorService.execute(command);
    }
    
    private static int toInt(String s) {
        return Integer.parseInt(s);
    }
}
